// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class upf extends buf {
    private static final upf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private hif zzg;

    static {
        upf upfVar = new upf();
        zzb = upfVar;
        buf.e(upf.class, upfVar);
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", ktf.w, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new upf();
        }
        if (i2 == 4) {
            return new bof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
