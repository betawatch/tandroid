// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pre extends odf {
    private static final pre zzg;
    private static volatile dmf zzh;
    private int zzc;
    private sre zzd;
    private ure zze;
    private lff zzf = umf.d;

    static {
        pre preVar = new pre();
        zzg = preVar;
        odf.g(pre.class, preVar);
    }

    public static ore l() {
        return (ore) ((kdf) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new pre();
            case 2:
                return new ore(zzg);
            case 3:
                return new smf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ire.class});
            case 4:
                return zzg;
            case 5:
                dmf dmfVar2 = zzh;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (pre.class) {
                    dmf dmfVar3 = zzh;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzh = jdfVar;
                        dmfVar = jdfVar;
                    }
                }
                return dmfVar;
            case 6:
                return (byte) 1;
            default:
                hpd.a();
            case 7:
                return null;
        }
    }

    public final void j(sre sreVar) {
        this.zzd = sreVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        lff lffVar = this.zzf;
        if (!lffVar.zza()) {
            int size = lffVar.size();
            this.zzf = lffVar.zza(size == 0 ? 10 : size << 1);
        }
        r3f.a(arrayList, this.zzf);
    }
}
