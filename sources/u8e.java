// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u8e extends bve {
    private static final u8e zzl;
    private static volatile r3f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private ywe zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private ywe zzk;

    static {
        u8e u8eVar = new u8e();
        zzl = u8eVar;
        bve.g(u8e.class, u8eVar);
    }

    public u8e() {
        i4f i4fVar = i4f.d;
        this.zzf = i4fVar;
        this.zzh = "";
        this.zzk = i4fVar;
    }

    public static t8e m() {
        return (t8e) ((xue) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new u8e();
            case 2:
                return new t8e(zzl);
            case 3:
                return new g4f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", oae.c, "zzh", "zzi", "zzj", "zzk", i9e.class});
            case 4:
                return zzl;
            case 5:
                r3f r3fVar2 = zzm;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (u8e.class) {
                    r3f r3fVar3 = zzm;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzm = wueVar;
                        r3fVar = wueVar;
                    }
                }
                return r3fVar;
            case 6:
                return (byte) 1;
            default:
                m6d.a();
            case 7:
                return null;
        }
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        ywe yweVar = this.zzk;
        if (!yweVar.zza()) {
            int size = yweVar.size();
            this.zzk = yweVar.zza(size == 0 ? 10 : size << 1);
        }
        ele.a(list, this.zzk);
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
