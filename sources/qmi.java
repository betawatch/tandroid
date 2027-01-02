// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qmi extends tri {
    private static final qmi zzb;
    private int zzd;
    private bsi zze;
    private bsi zzf;
    private eni zzg;

    static {
        qmi qmiVar = new qmi();
        zzb = qmiVar;
        tri.e(qmi.class, qmiVar);
    }

    public qmi() {
        pti ptiVar = pti.d;
        this.zze = ptiVar;
        this.zzf = ptiVar;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", nni.class, "zzf", eji.class, "zzg"});
        }
        if (i2 == 3) {
            return new qmi();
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
