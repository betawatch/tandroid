// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lye extends jhe {
    private static final lye zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        lye lyeVar = new lye();
        zzb = lyeVar;
        jhe.k(lye.class, lyeVar);
    }

    public static /* synthetic */ void n(lye lyeVar, String str) {
        lyeVar.zzd |= 8;
        lyeVar.zzh = str;
    }

    public static /* synthetic */ void o(lye lyeVar, String str) {
        str.getClass();
        lyeVar.zzd |= 2;
        lyeVar.zzf = str;
    }

    public static /* synthetic */ void p(lye lyeVar, int i) {
        lyeVar.zzd |= 16;
        lyeVar.zzi = i;
    }

    public static void q(lye lyeVar, int i) {
        lyeVar.zzg = c4c.e(i);
        lyeVar.zzd |= 4;
    }

    public static /* synthetic */ void r(lye lyeVar, int i) {
        lyeVar.zzd |= 1;
        lyeVar.zze = i;
    }

    public static sxe s() {
        return (sxe) zzb.f();
    }

    @Override // jhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", f6e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new lye();
        }
        if (i2 == 4) {
            return new sxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
