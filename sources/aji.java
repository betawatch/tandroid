// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class aji extends asi {
    private static final aji zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        aji ajiVar = new aji();
        zzb = ajiVar;
        asi.e(aji.class, ajiVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", jri.r, "zzf", rfi.n});
        }
        if (i2 == 3) {
            return new aji();
        }
        if (i2 == 4) {
            return new fmh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
