// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ice extends uye {
    private static final b0f zzd = new jgd((byte) 2);
    private static final ice zze;
    private static volatile k7f zzf;
    private g0f zzc = uye.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [b0f, jgd] */
    static {
        ice iceVar = new ice();
        zze = iceVar;
        uye.g(ice.class, iceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new ice();
            case 2:
                return new hce(zze);
            case 3:
                return new z7f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", jee.h});
            case 4:
                return zze;
            case 5:
                k7f k7fVar2 = zzf;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (ice.class) {
                    k7f k7fVar3 = zzf;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzf = pyeVar;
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
