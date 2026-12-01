// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nbe extends wxe {
    private static final nbe zzl;
    private static volatile l6f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        nbe nbeVar = new nbe();
        zzl = nbeVar;
        wxe.g(nbe.class, nbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new nbe();
            case 2:
                return new ibe(zzl);
            case 3:
                return new a7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", kde.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                l6f l6fVar2 = zzm;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (nbe.class) {
                    l6f l6fVar3 = zzm;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzm = rxeVar;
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
