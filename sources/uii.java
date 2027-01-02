// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uii extends tri {
    private static final uii zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        uii uiiVar = new uii();
        zzb = uiiVar;
        tri.e(uii.class, uiiVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", cri.r, "zzf", kfi.n});
        }
        if (i2 == 3) {
            return new uii();
        }
        if (i2 == 4) {
            return new ylh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
