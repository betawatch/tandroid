// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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

    public static /* synthetic */ void p(h1f h1fVar, i7f i7fVar) {
        h1fVar.zzf = i7fVar;
        h1fVar.zze = 4;
    }

    public static /* synthetic */ void q(h1f h1fVar, gaf gafVar) {
        h1fVar.zzf = gafVar;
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
            return new xte(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", bae.c, o5f.class, gaf.class, i7f.class, "zzh", bae.e});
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

    public final i7f n() {
        return this.zze == 4 ? (i7f) this.zzf : i7f.o();
    }
}
