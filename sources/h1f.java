// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h1f extends gle {
    private static final h1f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        h1f h1fVar = new h1f();
        zzb = h1fVar;
        gle.k(h1f.class, h1fVar);
    }

    public static void o(h1f h1fVar, f3f f3fVar) {
        h1fVar.zzh = f3fVar.a;
        h1fVar.zzd |= 2;
    }

    public static /* synthetic */ void p(h1f h1fVar, h7f h7fVar) {
        h1fVar.zzf = h7fVar;
        h1fVar.zze = 4;
    }

    public static /* synthetic */ void q(h1f h1fVar, faf fafVar) {
        h1fVar.zzf = fafVar;
        h1fVar.zze = 3;
    }

    public static /* synthetic */ void r(h1f h1fVar, int i) {
        h1fVar.zzg = i - 1;
        h1fVar.zzd |= 1;
    }

    public static p0f s() {
        return (p0f) zzb.f();
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", bae.c, n5f.class, faf.class, h7f.class, "zzh", bae.e});
        }
        if (i2 == 3) {
            return new h1f();
        }
        if (i2 == 4) {
            return new p0f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final h7f n() {
        return this.zze == 4 ? (h7f) this.zzf : h7f.o();
    }
}
