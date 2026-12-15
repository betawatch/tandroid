// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class aqf extends buf {
    private static final aqf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private juf zzg;
    private juf zzh;
    private int zzi;

    static {
        aqf aqfVar = new aqf();
        zzb = aqfVar;
        buf.e(aqf.class, aqfVar);
    }

    public aqf() {
        xvf xvfVar = xvf.d;
        this.zzg = xvfVar;
        this.zzh = xvfVar;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", bm2.y, "zzf", xl5.y, "zzg", nlf.class, "zzh", nlf.class, "zzi", bm2.r});
        }
        if (i2 == 3) {
            return new aqf();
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
