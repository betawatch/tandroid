// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ise extends sef {
    private static final ise zzg;
    private static volatile hnf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        ise iseVar = new ise();
        zzg = iseVar;
        sef.g(ise.class, iseVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new ise();
            case 2:
                return new gse(zzg);
            case 3:
                return new wnf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", iue.h, "zze", iue.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                hnf hnfVar2 = zzh;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (ise.class) {
                    hnf hnfVar3 = zzh;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzh = nefVar;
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
