// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qni extends tri {
    private static final qni zzb;
    private int zzd;
    private int zze;
    private bsi zzf;
    private bsi zzg;
    private int zzh;

    static {
        qni qniVar = new qni();
        zzb = qniVar;
        tri.e(qni.class, qniVar);
    }

    public qni() {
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
            return new qti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", cj2.y, "zzf", xli.class, "zzg", xli.class, "zzh"});
        }
        if (i2 == 3) {
            return new qni();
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
