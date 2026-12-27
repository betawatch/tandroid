// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tdg extends hzg {
    private static final tdg zzi;
    private static volatile x7h zzj;
    private int zzc;
    private adg zzd;
    private odg zze;
    private kdg zzf;
    private int zzg;
    private boolean zzh;

    static {
        tdg tdgVar = new tdg();
        zzi = tdgVar;
        hzg.g(tdg.class, tdgVar);
    }

    public static sdg k() {
        return (sdg) ((dzg) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new tdg();
            case 2:
                return new sdg(zzi);
            case 3:
                return new m8h(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                x7h x7hVar2 = zzj;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (tdg.class) {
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

    public final void j(kdg kdgVar) {
        this.zzf = kdgVar;
        this.zzc |= 4;
    }
}
