// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rdg extends hzg {
    private static final rdg zzh;
    private static volatile x7h zzi;
    private int zzc;
    private ycg zzd;
    private int zze;
    private idg zzf;
    private xcg zzg;

    static {
        rdg rdgVar = new rdg();
        zzh = rdgVar;
        hzg.g(rdg.class, rdgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new rdg();
            case 2:
                return new vcg(zzh);
            case 3:
                return new m8h(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                x7h x7hVar2 = zzi;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (rdg.class) {
                    x7h x7hVar3 = zzi;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzi = czgVar;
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
}
