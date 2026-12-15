// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mhe extends f3f {
    private static final mhe zzf;
    private static volatile vbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        mhe mheVar = new mhe();
        zzf = mheVar;
        f3f.g(mhe.class, mheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new mhe();
            case 2:
                return new sge(zzf);
            case 3:
                return new kcf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                vbf vbfVar2 = zzg;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (mhe.class) {
                    vbf vbfVar3 = zzg;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zzg = a3fVar;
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
