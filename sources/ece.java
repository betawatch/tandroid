// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ece extends wxe {
    private static final ece zzh;
    private static volatile l6f zzi;
    private int zzc;
    private lbe zzd;
    private int zze;
    private vbe zzf;
    private kbe zzg;

    static {
        ece eceVar = new ece();
        zzh = eceVar;
        wxe.g(ece.class, eceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new ece();
            case 2:
                return new ibe(zzh);
            case 3:
                return new a7f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                l6f l6fVar2 = zzi;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (ece.class) {
                    l6f l6fVar3 = zzi;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzi = rxeVar;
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
