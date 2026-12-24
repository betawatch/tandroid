// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gke extends p6f {
    private static final gke zzd;
    private static volatile fff zze;
    private m8f zzc = wff.d;

    static {
        gke gkeVar = new gke();
        zzd = gkeVar;
        p6f.g(gke.class, gkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new gke();
            case 2:
                return new dke(zzd);
            case 3:
                return new uff(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", yke.class});
            case 4:
                return zzd;
            case 5:
                fff fffVar2 = zze;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (gke.class) {
                    fff fffVar3 = zze;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zze = k6fVar;
                        fffVar = k6fVar;
                    }
                }
                return fffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }
}
