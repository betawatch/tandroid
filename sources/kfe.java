// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kfe extends j1f {
    private static final kfe zzg;
    private static volatile z9f zzh;
    private int zzc;
    private nfe zzd;
    private pfe zze;
    private g3f zzf = qaf.d;

    static {
        kfe kfeVar = new kfe();
        zzg = kfeVar;
        j1f.g(kfe.class, kfeVar);
    }

    public static jfe l() {
        return (jfe) ((f1f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new kfe();
            case 2:
                return new jfe(zzg);
            case 3:
                return new oaf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", dfe.class});
            case 4:
                return zzg;
            case 5:
                z9f z9fVar2 = zzh;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (kfe.class) {
                    z9f z9fVar3 = zzh;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzh = e1fVar;
                        z9fVar = e1fVar;
                    }
                }
                return z9fVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
            case 7:
                return null;
        }
    }

    public final void j(nfe nfeVar) {
        this.zzd = nfeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        g3f g3fVar = this.zzf;
        if (!g3fVar.zza()) {
            int size = g3fVar.size();
            this.zzf = g3fVar.zza(size == 0 ? 10 : size << 1);
        }
        lre.a(arrayList, this.zzf);
    }
}
