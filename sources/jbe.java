// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jbe extends wxe {
    private static final dze zzd = new kfd((byte) 2);
    private static final jbe zze;
    private static volatile l6f zzf;
    private ize zzc = wxe.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [dze, kfd] */
    static {
        jbe jbeVar = new jbe();
        zze = jbeVar;
        wxe.g(jbe.class, jbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new jbe();
            case 2:
                return new ibe(zze);
            case 3:
                return new a7f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", kde.h});
            case 4:
                return zze;
            case 5:
                l6f l6fVar2 = zzf;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (jbe.class) {
                    l6f l6fVar3 = zzf;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzf = rxeVar;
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
