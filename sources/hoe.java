// default package

/* loaded from: classes.dex */
public final class hoe extends zvd {
    private static volatile d6e zzbg;
    private static final hoe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        hoe hoeVar = new hoe();
        zzbiv = hoeVar;
        zvd.c(hoe.class, hoeVar);
    }

    public static goe j() {
        return (goe) ((xvd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d6e, java.lang.Object] */
    @Override // zvd
    public final Object a(int i) {
        d6e d6eVar;
        switch (soe.a[i - 1]) {
            case 1:
                return new hoe();
            case 2:
                return new goe(zzbiv);
            case 3:
                return new i7e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                d6e d6eVar2 = zzbg;
                if (d6eVar2 != null) {
                    return d6eVar2;
                }
                synchronized (hoe.class) {
                    d6e d6eVar3 = zzbg;
                    d6eVar = d6eVar3;
                    if (d6eVar3 == null) {
                        ?? yvdVar = new yvd();
                        zzbg = yvdVar;
                        d6eVar = yvdVar;
                    }
                }
                return d6eVar;
            case 6:
                return (byte) 1;
            default:
                i8d.b();
            case 7:
                return null;
        }
    }

    public final int e() {
        return this.zzya;
    }

    public final boolean f() {
        return (this.zzbb & 1) == 1;
    }

    public final String g() {
        return this.zzbis;
    }

    public final long h() {
        return this.zzbit;
    }

    public final long i() {
        return this.zzbiu;
    }

    public final void k(String str) {
        this.zzbb |= 2;
        this.zzbis = str;
    }

    public final void l(long j) {
        this.zzbb |= 4;
        this.zzbit = j;
    }

    public final void m(long j) {
        this.zzbb |= 8;
        this.zzbiu = j;
    }
}
