// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ske extends p6f {
    private static final ske zzg;
    private static volatile fff zzh;
    private int zzc;
    private vke zzd;
    private xke zze;
    private m8f zzf = wff.d;

    static {
        ske skeVar = new ske();
        zzg = skeVar;
        p6f.g(ske.class, skeVar);
    }

    public static rke l() {
        return (rke) ((l6f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new ske();
            case 2:
                return new rke(zzg);
            case 3:
                return new uff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", lke.class});
            case 4:
                return zzg;
            case 5:
                fff fffVar2 = zzh;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (ske.class) {
                    fff fffVar3 = zzh;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzh = k6fVar;
                        fffVar = k6fVar;
                    }
                }
                return fffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }

    public final void j(vke vkeVar) {
        this.zzd = vkeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        m8f m8fVar = this.zzf;
        if (!m8fVar.zza()) {
            int size = m8fVar.size();
            this.zzf = m8fVar.zza(size == 0 ? 10 : size << 1);
        }
        swe.a(arrayList, this.zzf);
    }
}
