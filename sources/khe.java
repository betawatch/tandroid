// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class khe extends d3f {
    private static final khe zzf;
    private static volatile tbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        khe kheVar = new khe();
        zzf = kheVar;
        d3f.g(khe.class, kheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new khe();
            case 2:
                return new qge(zzf);
            case 3:
                return new icf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                tbf tbfVar2 = zzg;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (khe.class) {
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
