// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class blf extends cqf {
    private static final blf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        blf blfVar = new blf();
        zzb = blfVar;
        cqf.e(blf.class, blfVar);
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            jj5 jj5Var = jj5.w;
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", jj5Var, "zzf", jj5Var});
        }
        if (i2 == 3) {
            return new blf();
        }
        if (i2 == 4) {
            return new dkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
