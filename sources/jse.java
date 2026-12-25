// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jse extends sef {
    private static final jse zzd;
    private static volatile hnf zze;
    private pgf zzc = ynf.d;

    static {
        jse jseVar = new jse();
        zzd = jseVar;
        sef.g(jse.class, jseVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new jse();
            case 2:
                return new gse(zzd);
            case 3:
                return new wnf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", bte.class});
            case 4:
                return zzd;
            case 5:
                hnf hnfVar2 = zze;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (jse.class) {
                    hnf hnfVar3 = zze;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zze = nefVar;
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
