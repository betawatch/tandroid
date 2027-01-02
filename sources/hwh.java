// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hwh extends hfh {
    private static final hwh zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        hwh hwhVar = new hwh();
        zzb = hwhVar;
        hfh.k(hwh.class, hwhVar);
    }

    public static /* synthetic */ void n(hwh hwhVar, String str) {
        hwhVar.zzd |= 8;
        hwhVar.zzh = str;
    }

    public static /* synthetic */ void o(hwh hwhVar, String str) {
        str.getClass();
        hwhVar.zzd |= 2;
        hwhVar.zzf = str;
    }

    public static /* synthetic */ void p(hwh hwhVar, int i) {
        hwhVar.zzd |= 16;
        hwhVar.zzi = i;
    }

    public static void q(hwh hwhVar, int i) {
        hwhVar.zzg = zlg.c(i);
        hwhVar.zzd |= 4;
    }

    public static /* synthetic */ void r(hwh hwhVar, int i) {
        hwhVar.zzd |= 1;
        hwhVar.zze = i;
    }

    public static ovh s() {
        return (ovh) zzb.f();
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", d4h.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new hwh();
        }
        if (i2 == 4) {
            return new ovh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
