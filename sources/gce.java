// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gce extends wxe {
    private static final gce zzi;
    private static volatile l6f zzj;
    private int zzc;
    private nbe zzd;
    private bce zze;
    private xbe zzf;
    private int zzg;
    private boolean zzh;

    static {
        gce gceVar = new gce();
        zzi = gceVar;
        wxe.g(gce.class, gceVar);
    }

    public static fce k() {
        return (fce) ((sxe) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l6f] */
    @Override // wxe
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new gce();
            case 2:
                return new fce(zzi);
            case 3:
                return new a7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                l6f l6fVar2 = zzj;
                if (l6fVar2 != null) {
                    return l6fVar2;
                }
                synchronized (gce.class) {
                    l6f l6fVar3 = zzj;
                    l6fVar = l6fVar3;
                    if (l6fVar3 == null) {
                        ?? rxeVar = new rxe();
                        zzj = rxeVar;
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

    public final void j(xbe xbeVar) {
        this.zzf = xbeVar;
        this.zzc |= 4;
    }
}
