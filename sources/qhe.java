// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qhe extends f3f {
    private static final qhe zzi;
    private static volatile vbf zzj;
    private int zzc;
    private xge zzd;
    private lhe zze;
    private hhe zzf;
    private int zzg;
    private boolean zzh;

    static {
        qhe qheVar = new qhe();
        zzi = qheVar;
        f3f.g(qhe.class, qheVar);
    }

    public static phe k() {
        return (phe) ((b3f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new qhe();
            case 2:
                return new phe(zzi);
            case 3:
                return new kcf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                vbf vbfVar2 = zzj;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (qhe.class) {
                    vbf vbfVar3 = zzj;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zzj = a3fVar;
                        vbfVar = a3fVar;
                    }
                }
                return vbfVar;
            case 6:
                return (byte) 1;
            default:
                zad.b();
            case 7:
                return null;
        }
    }

    public final void j(hhe hheVar) {
        this.zzf = hheVar;
        this.zzc |= 4;
    }
}
