// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class che extends d3f {
    private static final che zzj;
    private static volatile tbf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        che cheVar = new che();
        zzj = cheVar;
        d3f.g(che.class, cheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new che();
            case 2:
                return new qge(zzj);
            case 3:
                return new icf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", sie.f, "zze", sie.e, "zzf", sie.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                tbf tbfVar2 = zzk;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (che.class) {
                    tbf tbfVar3 = zzk;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zzk = y2fVar;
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
