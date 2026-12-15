// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kif extends buf {
    private static final kif zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private juf zzi;
    private juf zzj;
    private String zzk;

    static {
        kif kifVar = new kif();
        zzb = kifVar;
        buf.e(kif.class, kifVar);
    }

    public kif() {
        xvf xvfVar = xvf.d;
        this.zzi = xvfVar;
        this.zzj = xvfVar;
        this.zzk = "";
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", en7.h, "zzf", "zzg", bm2.r, "zzh", "zzi", dof.class, "zzj", dof.class, "zzk"});
        }
        if (i2 == 3) {
            return new kif();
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
