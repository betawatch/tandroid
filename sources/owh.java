// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class owh extends ofh {
    private static final owh zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        owh owhVar = new owh();
        zzb = owhVar;
        ofh.k(owh.class, owhVar);
    }

    public static /* synthetic */ void n(owh owhVar, String str) {
        owhVar.zzd |= 8;
        owhVar.zzh = str;
    }

    public static /* synthetic */ void o(owh owhVar, String str) {
        str.getClass();
        owhVar.zzd |= 2;
        owhVar.zzf = str;
    }

    public static /* synthetic */ void p(owh owhVar, int i) {
        owhVar.zzd |= 16;
        owhVar.zzi = i;
    }

    public static void q(owh owhVar, int i) {
        owhVar.zzg = emg.c(i);
        owhVar.zzd |= 4;
    }

    public static /* synthetic */ void r(owh owhVar, int i) {
        owhVar.zzd |= 1;
        owhVar.zze = i;
    }

    public static vvh s() {
        return (vvh) zzb.f();
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", k4h.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new owh();
        }
        if (i2 == 4) {
            return new vvh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
