// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jpf extends luf {
    private static final jpf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        jpf jpfVar = new jpf();
        zzb = jpfVar;
        luf.e(jpf.class, jpfVar);
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            zl5 zl5Var = zl5.w;
            return new iwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", zl5Var, "zzf", zl5Var});
        }
        if (i2 == 3) {
            return new jpf();
        }
        if (i2 == 4) {
            return new lof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
