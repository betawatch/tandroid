// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hnf extends isf {
    private static final hnf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        hnf hnfVar = new hnf();
        zzb = hnfVar;
        isf.e(hnf.class, hnfVar);
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            cl5 cl5Var = cl5.w;
            return new fuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", cl5Var, "zzf", cl5Var});
        }
        if (i2 == 3) {
            return new hnf();
        }
        if (i2 == 4) {
            return new jmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
