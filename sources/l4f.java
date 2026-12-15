// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class l4f extends vhe {
    private static final l4f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private d1f zzg;
    private p1f zzh;

    static {
        l4f l4fVar = new l4f();
        zzb = l4fVar;
        vhe.k(l4f.class, l4fVar);
    }

    public static /* synthetic */ void n(l4f l4fVar, xwe xweVar) {
        l4fVar.zzf = xweVar;
        l4fVar.zze = 2;
    }

    public static /* synthetic */ void o(l4f l4fVar, xxe xxeVar) {
        l4fVar.zzf = xxeVar;
        l4fVar.zze = 3;
    }

    public static /* synthetic */ void p(l4f l4fVar, nze nzeVar) {
        nzeVar.getClass();
        l4fVar.zzf = nzeVar;
        l4fVar.zze = 7;
    }

    public static /* synthetic */ void q(l4f l4fVar, d1f d1fVar) {
        d1fVar.getClass();
        l4fVar.zzg = d1fVar;
        l4fVar.zzd |= 1;
    }

    public static /* synthetic */ void r(l4f l4fVar, r5f r5fVar) {
        l4fVar.zzf = r5fVar;
        l4fVar.zze = 8;
    }

    public static /* synthetic */ void s(l4f l4fVar, g6f g6fVar) {
        l4fVar.zzf = g6fVar;
        l4fVar.zze = 4;
    }

    public static d4f t() {
        return (d4f) zzb.f();
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", xwe.class, xxe.class, g6f.class, n0f.class, "zzh", nze.class, r5f.class});
        }
        if (i2 == 3) {
            return new l4f();
        }
        if (i2 == 4) {
            return new d4f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
