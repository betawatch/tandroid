// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class eke extends p6f {
    private static final w7f zzd = new eod((byte) 2);
    private static final eke zze;
    private static volatile fff zzf;
    private b8f zzc = p6f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [eod, w7f] */
    static {
        eke ekeVar = new eke();
        zze = ekeVar;
        p6f.g(eke.class, ekeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new eke();
            case 2:
                return new dke(zze);
            case 3:
                return new uff(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", fme.h});
            case 4:
                return zze;
            case 5:
                fff fffVar2 = zzf;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (eke.class) {
                    fff fffVar3 = zzf;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzf = k6fVar;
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
