// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kbe extends wxe {
    private static final kbe zzg;
    private static volatile l6f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        kbe kbeVar = new kbe();
        zzg = kbeVar;
        wxe.g(kbe.class, kbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new kbe();
            case 2:
                return new ibe(zzg);
            case 3:
                return new a7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", kde.h, "zze", kde.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                l6f l6fVar2 = zzh;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (kbe.class) {
                    l6f l6fVar3 = zzh;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzh = rxeVar;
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
