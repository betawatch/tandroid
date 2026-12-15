// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hmf extends buf {
    private static final hmf zzb;
    private int zzd;
    private int zze;

    static {
        hmf hmfVar = new hmf();
        zzb = hmfVar;
        buf.e(hmf.class, hmfVar);
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", ohf.s});
        }
        if (i2 == 3) {
            return new hmf();
        }
        if (i2 == 4) {
            return new boe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
