// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nli extends tri {
    private static final nli zzb;
    private int zzd;
    private long zze;
    private zri zzf;
    private zri zzg;

    static {
        nli nliVar = new nli();
        zzb = nliVar;
        tri.e(nli.class, nliVar);
    }

    public nli() {
        xsi xsiVar = xsi.d;
        this.zzf = xsiVar;
        this.zzg = xsiVar;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new nli();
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
