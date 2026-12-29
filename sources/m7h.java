// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m7h extends ith {
    private static final m7h zzg;
    private static volatile x1i zzh;
    private int zzc;
    private p7h zzd;
    private r7h zze;
    private fvh zzf = p2i.d;

    static {
        m7h m7hVar = new m7h();
        zzg = m7hVar;
        ith.g(m7h.class, m7hVar);
    }

    public static l7h l() {
        return (l7h) ((eth) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new m7h();
            case 2:
                return new l7h(zzg);
            case 3:
                return new n2i(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", f7h.class});
            case 4:
                return zzg;
            case 5:
                x1i x1iVar2 = zzh;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (m7h.class) {
                    x1i x1iVar3 = zzh;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zzh = dthVar;
                        x1iVar = dthVar;
                    }
                }
                return x1iVar;
            case 6:
                return (byte) 1;
            default:
                i3g.b();
            case 7:
                return null;
        }
    }

    public final void j(p7h p7hVar) {
        this.zzd = p7hVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        fvh fvhVar = this.zzf;
        if (!fvhVar.zza()) {
            int size = fvhVar.size();
            this.zzf = fvhVar.zza(size == 0 ? 10 : size << 1);
        }
        ljh.a(arrayList, this.zzf);
    }
}
