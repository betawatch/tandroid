// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dfe extends a1f {
    private static final dfe zzg;
    private static volatile q9f zzh;
    private int zzc;
    private gfe zzd;
    private ife zze;
    private x2f zzf = haf.d;

    static {
        dfe dfeVar = new dfe();
        zzg = dfeVar;
        a1f.g(dfe.class, dfeVar);
    }

    public static cfe l() {
        return (cfe) ((w0f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new dfe();
            case 2:
                return new cfe(zzg);
            case 3:
                return new faf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", wee.class});
            case 4:
                return zzg;
            case 5:
                q9f q9fVar2 = zzh;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (dfe.class) {
                    q9f q9fVar3 = zzh;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzh = v0fVar;
                        q9fVar = v0fVar;
                    }
                }
                return q9fVar;
            case 6:
                return (byte) 1;
            default:
                t8d.b();
            case 7:
                return null;
        }
    }

    public final void j(gfe gfeVar) {
        this.zzd = gfeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        x2f x2fVar = this.zzf;
        if (!x2fVar.zza()) {
            int size = x2fVar.size();
            this.zzf = x2fVar.zza(size == 0 ? 10 : size << 1);
        }
        dre.a(arrayList, this.zzf);
    }
}
