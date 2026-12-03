// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nue extends lde {
    private static final nue zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        nue nueVar = new nue();
        zzb = nueVar;
        lde.k(nue.class, nueVar);
    }

    public static /* synthetic */ void n(nue nueVar, String str) {
        nueVar.zzd |= 8;
        nueVar.zzh = str;
    }

    public static /* synthetic */ void o(nue nueVar, String str) {
        str.getClass();
        nueVar.zzd |= 2;
        nueVar.zzf = str;
    }

    public static /* synthetic */ void p(nue nueVar, int i) {
        nueVar.zzd |= 16;
        nueVar.zzi = i;
    }

    public static void q(nue nueVar, int i) {
        nueVar.zzg = utb.e(i);
        nueVar.zzd |= 4;
    }

    public static /* synthetic */ void r(nue nueVar, int i) {
        nueVar.zzd |= 1;
        nueVar.zze = i;
    }

    public static ute s() {
        return (ute) zzb.f();
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", h2e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new nue();
        }
        if (i2 == 4) {
            return new ute(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
