// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ndg extends hzg {
    private static final ndg zzi;
    private static volatile x7h zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ndg ndgVar = new ndg();
        zzi = ndgVar;
        hzg.g(ndg.class, ndgVar);
    }

    public static mdg j() {
        return (mdg) ((dzg) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new ndg();
            case 2:
                return new mdg(zzi);
            case 3:
                return new m8h(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", xeg.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                x7h x7hVar2 = zzj;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (ndg.class) {
                    x7h x7hVar3 = zzj;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzj = czgVar;
                        x7hVar = czgVar;
                    }
                }
                return x7hVar;
            case 6:
                return (byte) 1;
            default:
                yaf.a();
            case 7:
                return null;
        }
    }

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
