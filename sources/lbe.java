// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lbe extends wxe {
    private static final lbe zzd;
    private static volatile l6f zze;
    private tze zzc = c7f.d;

    static {
        lbe lbeVar = new lbe();
        zzd = lbeVar;
        wxe.g(lbe.class, lbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new lbe();
            case 2:
                return new ibe(zzd);
            case 3:
                return new a7f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", dce.class});
            case 4:
                return zzd;
            case 5:
                l6f l6fVar2 = zze;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (lbe.class) {
                    l6f l6fVar3 = zze;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zze = rxeVar;
                        l6fVar = rxeVar;
                    }
                }
                return l6fVar;
            case 6:
                return (byte) 1;
            default:
                s5d.b();
            case 7:
                return null;
        }
    }
}
