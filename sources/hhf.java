// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hhf extends imf {
    private static final hhf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        hhf hhfVar = new hhf();
        zzb = hhfVar;
        imf.e(hhf.class, hhfVar);
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            og5 og5Var = og5.w;
            return new fof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", og5Var, "zzf", og5Var});
        }
        if (i2 == 3) {
            return new hhf();
        }
        if (i2 == 4) {
            return new jgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
