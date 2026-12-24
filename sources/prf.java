// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class prf extends xxf {
    private static final prf zzb;
    private int zzd;
    private long zze;
    private dyf zzf;
    private dyf zzg;

    static {
        prf prfVar = new prf();
        zzb = prfVar;
        xxf.e(prf.class, prfVar);
    }

    public prf() {
        bzf bzfVar = bzf.d;
        this.zzf = bzfVar;
        this.zzg = bzfVar;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new prf();
        }
        if (i2 == 4) {
            return new xre(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
