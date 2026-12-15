// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class njf extends buf {
    private static final njf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        njf njfVar = new njf();
        zzb = njfVar;
        buf.e(njf.class, njfVar);
    }

    public static mjf l() {
        return (mjf) zzb.j();
    }

    public static /* synthetic */ void m(njf njfVar, int i) {
        njfVar.zzd |= 2;
        njfVar.zzf = i;
    }

    public static /* synthetic */ void n(njf njfVar, int i) {
        njfVar.zzd |= 4;
        njfVar.zzg = i;
    }

    public static /* synthetic */ void o(njf njfVar, boolean z) {
        njfVar.zzd |= 8;
        njfVar.zzh = z;
    }

    public static /* synthetic */ void p(njf njfVar, int i) {
        njfVar.zze = i - 1;
        njfVar.zzd |= 1;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new njf();
        }
        if (i2 == 4) {
            return new mjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
