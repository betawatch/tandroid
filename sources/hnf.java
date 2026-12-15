// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hnf extends buf {
    private static final hnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        hnf hnfVar = new hnf();
        zzb = hnfVar;
        buf.e(hnf.class, hnfVar);
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", xl5.s, "zzf", "zzg", iuf.F});
        }
        if (i2 == 3) {
            return new hnf();
        }
        if (i2 == 4) {
            return new boe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = bufVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
