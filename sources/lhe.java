// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lhe extends d3f {
    private static final lhe zzf;
    private static volatile tbf zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        lhe lheVar = new lhe();
        zzf = lheVar;
        d3f.g(lhe.class, lheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new lhe();
            case 2:
                return new qge(zzf);
            case 3:
                return new icf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                tbf tbfVar2 = zzg;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (lhe.class) {
                    tbf tbfVar3 = zzg;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zzg = y2fVar;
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
