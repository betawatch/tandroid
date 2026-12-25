// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cte extends sef {
    private static final cte zzh;
    private static volatile hnf zzi;
    private int zzc;
    private jse zzd;
    private int zze;
    private tse zzf;
    private ise zzg;

    static {
        cte cteVar = new cte();
        zzh = cteVar;
        sef.g(cte.class, cteVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new cte();
            case 2:
                return new gse(zzh);
            case 3:
                return new wnf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                hnf hnfVar2 = zzi;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (cte.class) {
                    hnf hnfVar3 = zzi;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzi = nefVar;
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
