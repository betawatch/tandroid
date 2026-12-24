// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ske extends q6f {
    private static final ske zzg;
    private static volatile gff zzh;
    private int zzc;
    private vke zzd;
    private xke zze;
    private n8f zzf = xff.d;

    static {
        ske skeVar = new ske();
        zzg = skeVar;
        q6f.g(ske.class, skeVar);
    }

    public static rke l() {
        return (rke) ((m6f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new ske();
            case 2:
                return new rke(zzg);
            case 3:
                return new vff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", lke.class});
            case 4:
                return zzg;
            case 5:
                gff gffVar2 = zzh;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (ske.class) {
                    gff gffVar3 = zzh;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzh = l6fVar;
                        gffVar = l6fVar;
                    }
                }
                return gffVar;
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
        n8f n8fVar = this.zzf;
        if (!n8fVar.zza()) {
            int size = n8fVar.size();
            this.zzf = n8fVar.zza(size == 0 ? 10 : size << 1);
        }
        swe.a(arrayList, this.zzf);
    }
}
