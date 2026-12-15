// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ohe extends f3f {
    private static final ohe zzh;
    private static volatile vbf zzi;
    private int zzc;
    private vge zzd;
    private int zze;
    private fhe zzf;
    private uge zzg;

    static {
        ohe oheVar = new ohe();
        zzh = oheVar;
        f3f.g(ohe.class, oheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new ohe();
            case 2:
                return new sge(zzh);
            case 3:
                return new kcf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                vbf vbfVar2 = zzi;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (ohe.class) {
                    vbf vbfVar3 = zzi;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zzi = a3fVar;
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
}
