// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uge extends f3f {
    private static final uge zzg;
    private static volatile vbf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        uge ugeVar = new uge();
        zzg = ugeVar;
        f3f.g(uge.class, ugeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new uge();
            case 2:
                return new sge(zzg);
            case 3:
                return new kcf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", uie.h, "zze", uie.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                vbf vbfVar2 = zzh;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (uge.class) {
                    vbf vbfVar3 = zzh;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zzh = a3fVar;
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
