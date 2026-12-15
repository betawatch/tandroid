// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ohe extends d3f {
    private static final ohe zzi;
    private static volatile tbf zzj;
    private int zzc;
    private vge zzd;
    private jhe zze;
    private fhe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ohe oheVar = new ohe();
        zzi = oheVar;
        d3f.g(ohe.class, oheVar);
    }

    public static nhe k() {
        return (nhe) ((z2f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new ohe();
            case 2:
                return new nhe(zzi);
            case 3:
                return new icf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                tbf tbfVar2 = zzj;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (ohe.class) {
                    tbf tbfVar3 = zzj;
                    tbfVar = tbfVar3;
                    if (tbfVar3 == null) {
                        ?? y2fVar = new y2f();
                        zzj = y2fVar;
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

    public final void j(fhe fheVar) {
        this.zzf = fheVar;
        this.zzc |= 4;
    }
}
