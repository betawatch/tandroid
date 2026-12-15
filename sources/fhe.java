// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fhe extends d3f {
    private static final fhe zzg;
    private static volatile tbf zzh;
    private int zzc;
    private ihe zzd;
    private khe zze;
    private a5f zzf = kcf.d;

    static {
        fhe fheVar = new fhe();
        zzg = fheVar;
        d3f.g(fhe.class, fheVar);
    }

    public static ehe l() {
        return (ehe) ((z2f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, tbf] */
    @Override // d3f
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new fhe();
            case 2:
                return new ehe(zzg);
            case 3:
                return new icf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", yge.class});
            case 4:
                return zzg;
            case 5:
                tbf tbfVar2 = zzh;
                if (tbfVar2 != null) {
                    return tbfVar2;
                }
                synchronized (fhe.class) {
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

    public final void j(ihe iheVar) {
        this.zzd = iheVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        a5f a5fVar = this.zzf;
        if (!a5fVar.zza()) {
            int size = a5fVar.size();
            this.zzf = a5fVar.zza(size == 0 ? 10 : size << 1);
        }
        gte.a(arrayList, this.zzf);
    }
}
