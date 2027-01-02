// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bni extends tri {
    private static final bni zzb;
    private int zzd;
    private String zze = "";
    private bsi zzf;
    private bsi zzg;
    private boolean zzh;

    static {
        bni bniVar = new bni();
        zzb = bniVar;
        tri.e(bni.class, bniVar);
    }

    public bni() {
        pti ptiVar = pti.d;
        this.zzf = ptiVar;
        this.zzg = ptiVar;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", fki.class, "zzg", iji.class, "zzh"});
        }
        if (i2 == 3) {
            return new bni();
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
