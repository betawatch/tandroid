// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ree extends p0f {
    private static final ree zzg;
    private static volatile f9f zzh;
    private int zzc;
    private uee zzd;
    private wee zze;
    private m2f zzf = w9f.d;

    static {
        ree reeVar = new ree();
        zzg = reeVar;
        p0f.g(ree.class, reeVar);
    }

    public static qee l() {
        return (qee) ((l0f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new ree();
            case 2:
                return new qee(zzg);
            case 3:
                return new u9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", kee.class});
            case 4:
                return zzg;
            case 5:
                f9f f9fVar2 = zzh;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (ree.class) {
                    f9f f9fVar3 = zzh;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzh = k0fVar;
                        f9fVar = k0fVar;
                    }
                }
                return f9fVar;
            case 6:
                return (byte) 1;
            default:
                i8d.b();
            case 7:
                return null;
        }
    }

    public final void j(uee ueeVar) {
        this.zzd = ueeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        m2f m2fVar = this.zzf;
        if (!m2fVar.zza()) {
            int size = m2fVar.size();
            this.zzf = m2fVar.zza(size == 0 ? 10 : size << 1);
        }
        sqe.a(arrayList, this.zzf);
    }
}
