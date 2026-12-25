// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bte extends sef {
    private static final bte zzf;
    private static volatile hnf zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        bte bteVar = new bte();
        zzf = bteVar;
        sef.g(bte.class, bteVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new bte();
            case 2:
                return new gse(zzf);
            case 3:
                return new wnf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                hnf hnfVar2 = zzg;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (bte.class) {
                    hnf hnfVar3 = zzg;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzg = nefVar;
                        hnfVar = nefVar;
                    }
                }
                return hnfVar;
            case 6:
                return (byte) 1;
            default:
                pod.b();
            case 7:
                return null;
        }
    }
}
