// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hbe extends wxe {
    private static final hbe zzf;
    private static volatile l6f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        hbe hbeVar = new hbe();
        zzf = hbeVar;
        wxe.g(hbe.class, hbeVar);
    }

    public static gbe k() {
        return (gbe) ((sxe) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new hbe();
            case 2:
                return new gbe(zzf);
            case 3:
                return new a7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                l6f l6fVar2 = zzg;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (hbe.class) {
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
