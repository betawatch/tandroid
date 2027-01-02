// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fgi extends tri {
    private static final fgi zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private bsi zzi;
    private bsi zzj;
    private String zzk;

    static {
        fgi fgiVar = new fgi();
        zzb = fgiVar;
        tri.e(fgi.class, fgiVar);
    }

    public fgi() {
        pti ptiVar = pti.d;
        this.zzi = ptiVar;
        this.zzj = ptiVar;
        this.zzk = "";
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", kci.n, "zzf", "zzg", qh7.r, "zzh", "zzi", xli.class, "zzj", xli.class, "zzk"});
        }
        if (i2 == 3) {
            return new fgi();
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
