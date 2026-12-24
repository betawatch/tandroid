// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class utf extends xxf {
    private static final utf zzb;
    private int zzd;
    private int zze;
    private fyf zzf;
    private fyf zzg;
    private int zzh;

    static {
        utf utfVar = new utf();
        zzb = utfVar;
        xxf.e(utf.class, utfVar);
    }

    public utf() {
        tzf tzfVar = tzf.d;
        this.zzf = tzfVar;
        this.zzg = tzfVar;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", gxf.x, "zzf", zrf.class, "zzg", zrf.class, "zzh"});
        }
        if (i2 == 3) {
            return new utf();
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
