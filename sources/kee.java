// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kee extends p0f {
    private static final kee zzl;
    private static volatile f9f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private m2f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private m2f zzk;

    static {
        kee keeVar = new kee();
        zzl = keeVar;
        p0f.g(kee.class, keeVar);
    }

    public kee() {
        w9f w9fVar = w9f.d;
        this.zzf = w9fVar;
        this.zzh = "";
        this.zzk = w9fVar;
    }

    public static jee m() {
        return (jee) ((l0f) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new kee();
            case 2:
                return new jee(zzl);
            case 3:
                return new u9f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", ege.c, "zzh", "zzi", "zzj", "zzk", yee.class});
            case 4:
                return zzl;
            case 5:
                f9f f9fVar2 = zzm;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (kee.class) {
                    f9f f9fVar3 = zzm;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzm = k0fVar;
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

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        m2f m2fVar = this.zzk;
        if (!m2fVar.zza()) {
            int size = m2fVar.size();
            this.zzk = m2fVar.zza(size == 0 ? 10 : size << 1);
        }
        sqe.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
