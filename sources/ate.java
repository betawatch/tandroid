// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ate extends sef {
    private static final ate zzf;
    private static volatile hnf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ate ateVar = new ate();
        zzf = ateVar;
        sef.g(ate.class, ateVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new ate();
            case 2:
                return new gse(zzf);
            case 3:
                return new wnf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                hnf hnfVar2 = zzg;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (ate.class) {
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
