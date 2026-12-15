// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rge extends d3f {
    private static final k4f zzd = new skd((byte) 2);
    private static final rge zze;
    private static volatile tbf zzf;
    private p4f zzc = d3f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [k4f, skd] */
    static {
        rge rgeVar = new rge();
        zze = rgeVar;
        d3f.g(rge.class, rgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new rge();
            case 2:
                return new qge(zze);
            case 3:
                return new icf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", sie.h});
            case 4:
                return zze;
            case 5:
                tbf tbfVar2 = zzf;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (rge.class) {
                    tbf tbfVar3 = zzf;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zzf = y2fVar;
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
