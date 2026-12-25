// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sse extends sef {
    private static final sse zzj;
    private static volatile hnf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        sse sseVar = new sse();
        zzj = sseVar;
        sef.g(sse.class, sseVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new sse();
            case 2:
                return new gse(zzj);
            case 3:
                return new wnf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", iue.f, "zze", iue.e, "zzf", iue.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                hnf hnfVar2 = zzk;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (sse.class) {
                    hnf hnfVar3 = zzk;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzk = nefVar;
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
