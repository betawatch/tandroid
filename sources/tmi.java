// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tmi extends tri {
    private static final tmi zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        tmi tmiVar = new tmi();
        zzb = tmiVar;
        tri.e(tmi.class, tmiVar);
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            hjh hjhVar = hjh.w;
            return new qti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", hjhVar, "zzf", hjhVar});
        }
        if (i2 == 3) {
            return new tmi();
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
