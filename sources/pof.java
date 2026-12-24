// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pof extends xxf {
    private static final pof zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        pof pofVar = new pof();
        zzb = pofVar;
        xxf.e(pof.class, pofVar);
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new pof();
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
