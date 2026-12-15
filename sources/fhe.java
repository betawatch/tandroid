// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fhe extends f3f {
    private static final fhe zzj;
    private static volatile vbf zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        fhe fheVar = new fhe();
        zzj = fheVar;
        f3f.g(fhe.class, fheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new fhe();
            case 2:
                return new sge(zzj);
            case 3:
                return new kcf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                vbf vbfVar2 = zzk;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (fhe.class) {
                    vbf vbfVar3 = zzk;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zzk = a3fVar;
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
