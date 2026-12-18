// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g8f extends dse {
    private static final g8f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        g8f g8fVar = new g8f();
        zzb = g8fVar;
        dse.k(g8f.class, g8fVar);
    }

    public static void o(g8f g8fVar, eaf eafVar) {
        g8fVar.zzh = eafVar.a;
        g8fVar.zzd |= 2;
    }

    public static /* synthetic */ void p(g8f g8fVar, gef gefVar) {
        g8fVar.zzf = gefVar;
        g8fVar.zze = 4;
    }

    public static /* synthetic */ void q(g8f g8fVar, ehf ehfVar) {
        g8fVar.zzf = ehfVar;
        g8fVar.zze = 3;
    }

    public static /* synthetic */ void r(g8f g8fVar, int i) {
        g8fVar.zzg = i - 1;
        g8fVar.zzd |= 1;
    }

    public static o7f s() {
        return (o7f) zzb.f();
    }

    @Override // dse
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v0f(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", yge.c, mcf.class, ehf.class, gef.class, "zzh", yge.e});
        }
        if (i2 == 3) {
            return new g8f();
        }
        if (i2 == 4) {
            return new o7f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final gef n() {
        return this.zze == 4 ? (gef) this.zzf : gef.o();
    }
}
