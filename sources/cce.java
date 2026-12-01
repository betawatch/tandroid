// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cce extends wxe {
    private static final cce zzf;
    private static volatile l6f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        cce cceVar = new cce();
        zzf = cceVar;
        wxe.g(cce.class, cceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new cce();
            case 2:
                return new ibe(zzf);
            case 3:
                return new a7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                l6f l6fVar2 = zzg;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (cce.class) {
                    l6f l6fVar3 = zzg;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzg = rxeVar;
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
