// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eni extends tri {
    private static final eni zzb;
    private int zzd;
    private cgi zze;

    static {
        eni eniVar = new eni();
        zzb = eniVar;
        tri.e(eni.class, eniVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new eni();
        }
        if (i2 == 4) {
            return new vli(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
