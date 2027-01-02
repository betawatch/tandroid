// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jfi extends tri {
    private static final xri zzb = new ulf();
    private static final jfi zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private wri zzh = uri.d;

    static {
        jfi jfiVar = new jfi();
        zzd = jfiVar;
        tri.e(jfi.class, jfiVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", qii.H});
        }
        if (i2 == 3) {
            return new jfi();
        }
        if (i2 == 4) {
            return new ylh(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
