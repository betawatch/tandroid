// default package

/* loaded from: classes.dex */
public final class soe extends lwd {
    private static volatile p6e zzbg;
    private static final soe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        soe soeVar = new soe();
        zzbiv = soeVar;
        lwd.c(soe.class, soeVar);
    }

    public static roe j() {
        return (roe) ((jwd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, p6e] */
    @Override // lwd
    public final Object a(int i) {
        p6e p6eVar;
        switch (dpe.a[i - 1]) {
            case 1:
                return new soe();
            case 2:
                return new roe(zzbiv);
            case 3:
                return new u7e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                p6e p6eVar2 = zzbg;
                if (p6eVar2 != null) {
                    return p6eVar2;
                }
                synchronized (soe.class) {
                    p6e p6eVar3 = zzbg;
                    p6eVar = p6eVar3;
                    if (p6eVar3 == null) {
                        ?? kwdVar = new kwd();
                        zzbg = kwdVar;
                        p6eVar = kwdVar;
                    }
                }
                return p6eVar;
            case 6:
                return (byte) 1;
            default:
                t8d.b();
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
