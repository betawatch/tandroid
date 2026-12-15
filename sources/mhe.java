// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mhe extends d3f {
    private static final mhe zzh;
    private static volatile tbf zzi;
    private int zzc;
    private tge zzd;
    private int zze;
    private dhe zzf;
    private sge zzg;

    static {
        mhe mheVar = new mhe();
        zzh = mheVar;
        d3f.g(mhe.class, mheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new mhe();
            case 2:
                return new qge(zzh);
            case 3:
                return new icf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                tbf tbfVar2 = zzi;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (mhe.class) {
                    tbf tbfVar3 = zzi;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zzi = y2fVar;
                        tbfVar = y2fVar;
                    }
                }
                return tbfVar;
            case 6:
                return (byte) 1;
            default:
                xad.b();
            case 7:
                return null;
        }
    }
}
