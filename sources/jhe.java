// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jhe extends h3f {
    private static final jhe zzg;
    private static volatile xbf zzh;
    private int zzc;
    private mhe zzd;
    private ohe zze;
    private e5f zzf = ocf.d;

    static {
        jhe jheVar = new jhe();
        zzg = jheVar;
        h3f.g(jhe.class, jheVar);
    }

    public static ihe l() {
        return (ihe) ((d3f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new jhe();
            case 2:
                return new ihe(zzg);
            case 3:
                return new mcf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", che.class});
            case 4:
                return zzg;
            case 5:
                xbf xbfVar2 = zzh;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (jhe.class) {
                    xbf xbfVar3 = zzh;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzh = c3fVar;
                        xbfVar = c3fVar;
                    }
                }
                return xbfVar;
            case 6:
                return (byte) 1;
            default:
                bbd.b();
            case 7:
                return null;
        }
    }

    public final void j(mhe mheVar) {
        this.zzd = mheVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        e5f e5fVar = this.zzf;
        if (!e5fVar.zza()) {
            int size = e5fVar.size();
            this.zzf = e5fVar.zza(size == 0 ? 10 : size << 1);
        }
        kte.a(arrayList, this.zzf);
    }
}
