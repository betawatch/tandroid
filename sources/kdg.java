// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kdg extends hzg {
    private static final kdg zzg;
    private static volatile x7h zzh;
    private int zzc;
    private ndg zzd;
    private pdg zze;
    private e1h zzf = o8h.d;

    static {
        kdg kdgVar = new kdg();
        zzg = kdgVar;
        hzg.g(kdg.class, kdgVar);
    }

    public static jdg l() {
        return (jdg) ((dzg) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new kdg();
            case 2:
                return new jdg(zzg);
            case 3:
                return new m8h(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ddg.class});
            case 4:
                return zzg;
            case 5:
                x7h x7hVar2 = zzh;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (kdg.class) {
                    x7h x7hVar3 = zzh;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzh = czgVar;
                        x7hVar = czgVar;
                    }
                }
                return x7hVar;
            case 6:
                return (byte) 1;
            default:
                yaf.a();
            case 7:
                return null;
        }
    }

    public final void j(ndg ndgVar) {
        this.zzd = ndgVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        e1h e1hVar = this.zzf;
        if (!e1hVar.zza()) {
            int size = e1hVar.size();
            this.zzf = e1hVar.zza(size == 0 ? 10 : size << 1);
        }
        kpg.a(arrayList, this.zzf);
    }
}
