// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tge extends d3f {
    private static final tge zzd;
    private static volatile tbf zze;
    private a5f zzc = kcf.d;

    static {
        tge tgeVar = new tge();
        zzd = tgeVar;
        d3f.g(tge.class, tgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new tge();
            case 2:
                return new qge(zzd);
            case 3:
                return new icf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", lhe.class});
            case 4:
                return zzd;
            case 5:
                tbf tbfVar2 = zze;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (tge.class) {
                    tbf tbfVar3 = zze;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zze = y2fVar;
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
