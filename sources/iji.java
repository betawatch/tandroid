// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iji extends tri {
    private static final iji zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        iji ijiVar = new iji();
        zzb = ijiVar;
        tri.e(iji.class, ijiVar);
    }

    public static hji l() {
        return (hji) zzb.j();
    }

    public static /* synthetic */ void m(iji ijiVar, String str) {
        str.getClass();
        ijiVar.zzd |= 1;
        ijiVar.zze = str;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new iji();
        }
        if (i2 == 4) {
            return new hji(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
