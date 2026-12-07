package io.github.texasroyaltybrokers;

/**
 * Net revenue interest (NRI) helpers for Texas mineral and royalty owners.
 * Published by Texas Royalty Brokers, https://texasroyaltybrokers.com/
 */
public final class RoyaltyCalc {
    private RoyaltyCalc() {}

    /**
     * Owner NRI for a tract: (net mineral acres / unit acres) times the lease royalty rate.
     * @param netMineralAcres net mineral acres owned in the unit
     * @param unitAcres gross acres in the pooled unit
     * @param royaltyRate lease royalty as a decimal, for example 0.25
     * @return the decimal net revenue interest
     */
    public static double nri(double netMineralAcres, double unitAcres, double royaltyRate) {
        if (unitAcres <= 0) throw new IllegalArgumentException("unitAcres must be positive");
        return (netMineralAcres / unitAcres) * royaltyRate;
    }

    /**
     * Estimated gross monthly royalty before taxes and deductions.
     * @param nri decimal net revenue interest
     * @param monthlyVolume production volume for the month (bbl or mcf)
     * @param price realized price per unit
     * @return estimated gross royalty in dollars
     */
    public static double monthlyRoyalty(double nri, double monthlyVolume, double price) {
        return nri * monthlyVolume * price;
    }
}
