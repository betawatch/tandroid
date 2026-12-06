// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hve extends ffe {
    private static final hve zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        hve hveVar = new hve();
        zzb = hveVar;
        ffe.k(hve.class, hveVar);
    }

    public static void o(hve hveVar, fxe fxeVar) {
        hveVar.zzh = fxeVar.a;
        hveVar.zzd |= 2;
    }

    public static /* synthetic */ void p(hve hveVar, h1f h1fVar) {
        hveVar.zzf = h1fVar;
        hveVar.zze = 4;
    }

    public static /* synthetic */ void q(hve hveVar, f4f f4fVar) {
        hveVar.zzf = f4fVar;
        hveVar.zze = 3;
    }

    public static /* synthetic */ void r(hve hveVar, int i) {
        hveVar.zzg = i - 1;
        hveVar.zzd |= 1;
    }

    public static pue s() {
        return (pue) zzb.f();
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", b4e.c, nze.class, f4f.class, h1f.class, "zzh", b4e.e});
        }
        if (i2 == 3) {
            return new hve();
        }
        if (i2 == 4) {
            return new pue(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final h1f n() {
        return this.zze == 4 ? (h1f) this.zzf : h1f.o();
    }
}
