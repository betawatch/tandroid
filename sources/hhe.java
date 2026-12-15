// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hhe extends f3f {
    private static final hhe zzg;
    private static volatile vbf zzh;
    private int zzc;
    private khe zzd;
    private mhe zze;
    private c5f zzf = mcf.d;

    static {
        hhe hheVar = new hhe();
        zzg = hheVar;
        f3f.g(hhe.class, hheVar);
    }

    public static ghe l() {
        return (ghe) ((b3f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new hhe();
            case 2:
                return new ghe(zzg);
            case 3:
                return new kcf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ahe.class});
            case 4:
                return zzg;
            case 5:
                vbf vbfVar2 = zzh;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (hhe.class) {
                    vbf vbfVar3 = zzh;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zzh = a3fVar;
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

    public final void j(khe kheVar) {
        this.zzd = kheVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        c5f c5fVar = this.zzf;
        if (!c5fVar.zza()) {
            int size = c5fVar.size();
            this.zzf = c5fVar.zza(size == 0 ? 10 : size << 1);
        }
        ite.a(arrayList, this.zzf);
    }
}
