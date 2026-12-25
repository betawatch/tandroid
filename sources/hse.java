// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hse extends sef {
    private static final agf zzd = new k3d((byte) 3);
    private static final hse zze;
    private static volatile hnf zzf;
    private egf zzc = sef.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [agf, k3d] */
    static {
        hse hseVar = new hse();
        zze = hseVar;
        sef.g(hse.class, hseVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new hse();
            case 2:
                return new gse(zze);
            case 3:
                return new wnf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", iue.h});
            case 4:
                return zze;
            case 5:
                hnf hnfVar2 = zzf;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (hse.class) {
                    hnf hnfVar3 = zzf;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzf = nefVar;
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
