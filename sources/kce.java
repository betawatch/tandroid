// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kce extends uye {
    private static final kce zzd;
    private static volatile k7f zze;
    private r0f zzc = b8f.d;

    static {
        kce kceVar = new kce();
        zzd = kceVar;
        uye.g(kce.class, kceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new kce();
            case 2:
                return new hce(zzd);
            case 3:
                return new z7f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", cde.class});
            case 4:
                return zzd;
            case 5:
                k7f k7fVar2 = zze;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (kce.class) {
                    k7f k7fVar3 = zze;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zze = pyeVar;
                        k7fVar = pyeVar;
                    }
                }
                return k7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }
}
