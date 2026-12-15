// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sge extends d3f {
    private static final sge zzg;
    private static volatile tbf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        sge sgeVar = new sge();
        zzg = sgeVar;
        d3f.g(sge.class, sgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new sge();
            case 2:
                return new qge(zzg);
            case 3:
                return new icf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", sie.h, "zze", sie.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                tbf tbfVar2 = zzh;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (sge.class) {
                    tbf tbfVar3 = zzh;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zzh = y2fVar;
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
