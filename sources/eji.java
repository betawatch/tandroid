// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eji extends tri {
    private static final eji zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private cgi zzg;

    static {
        eji ejiVar = new eji();
        zzb = ejiVar;
        tri.e(eji.class, ejiVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", cj2.r, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new eji();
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
