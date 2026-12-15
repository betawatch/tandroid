// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class akf extends buf {
    private static final akf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        akf akfVar = new akf();
        zzb = akfVar;
        buf.e(akf.class, akfVar);
    }

    public static yjf l() {
        return (yjf) zzb.j();
    }

    public static /* synthetic */ void m(akf akfVar, int i) {
        akfVar.zzd |= 2;
        akfVar.zzf = i;
    }

    public static /* synthetic */ void n(akf akfVar, int i) {
        akfVar.zze = i - 1;
        akfVar.zzd |= 1;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", ukf.y, "zzf"});
        }
        if (i2 == 3) {
            return new akf();
        }
        if (i2 == 4) {
            return new yjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
