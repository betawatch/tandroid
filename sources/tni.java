// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tni extends tri {
    private static final tni zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private bsi zzg;
    private bsi zzh;
    private int zzi;

    static {
        tni tniVar = new tni();
        zzb = tniVar;
        tri.e(tni.class, tniVar);
    }

    public tni() {
        pti ptiVar = pti.d;
        this.zzg = ptiVar;
        this.zzh = ptiVar;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", qh7.y, "zzf", hjh.y, "zzg", iji.class, "zzh", iji.class, "zzi", qh7.r});
        }
        if (i2 == 3) {
            return new tni();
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
