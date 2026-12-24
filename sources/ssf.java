// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ssf extends xxf {
    private static final ssf zzb;
    private int zzd;
    private fyf zze;
    private fyf zzf;
    private itf zzg;

    static {
        ssf ssfVar = new ssf();
        zzb = ssfVar;
        xxf.e(ssf.class, ssfVar);
    }

    public ssf() {
        tzf tzfVar = tzf.d;
        this.zze = tzfVar;
        this.zzf = tzfVar;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", rtf.class, "zzf", epf.class, "zzg"});
        }
        if (i2 == 3) {
            return new ssf();
        }
        if (i2 == 4) {
            return new xrf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
