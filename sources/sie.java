// default package

/* loaded from: classes.dex */
public final class sie extends jqd {
    private static volatile n0e zzbg;
    private static final sie zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        sie sieVar = new sie();
        zzbiv = sieVar;
        jqd.c(sie.class, sieVar);
    }

    public static rie j() {
        return (rie) ((hqd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, n0e] */
    @Override // jqd
    public final Object a(int i) {
        n0e n0eVar;
        switch (dje.a[i - 1]) {
            case 1:
                return new sie();
            case 2:
                return new rie(zzbiv);
            case 3:
                return new s1e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                n0e n0eVar2 = zzbg;
                if (n0eVar2 != null) {
                    return n0eVar2;
                }
                synchronized (sie.class) {
                    n0e n0eVar3 = zzbg;
                    n0eVar = n0eVar3;
                    if (n0eVar3 == null) {
                        ?? iqdVar = new iqd();
                        zzbg = iqdVar;
                        n0eVar = iqdVar;
                    }
                }
                return n0eVar;
            case 6:
                return (byte) 1;
            default:
                m6d.a();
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
