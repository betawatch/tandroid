// default package

/* loaded from: classes.dex */
public final class lke extends bsd {
    private static volatile g2e zzbg;
    private static final lke zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        lke lkeVar = new lke();
        zzbiv = lkeVar;
        bsd.c(lke.class, lkeVar);
    }

    public static kke j() {
        return (kke) ((zrd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g2e, java.lang.Object] */
    @Override // bsd
    public final Object a(int i) {
        g2e g2eVar;
        switch (wke.a[i - 1]) {
            case 1:
                return new lke();
            case 2:
                return new kke(zzbiv);
            case 3:
                return new l3e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                g2e g2eVar2 = zzbg;
                if (g2eVar2 != null) {
                    return g2eVar2;
                }
                synchronized (lke.class) {
                    g2e g2eVar3 = zzbg;
                    g2eVar = g2eVar3;
                    if (g2eVar3 == null) {
                        ?? asdVar = new asd();
                        zzbg = asdVar;
                        g2eVar = asdVar;
                    }
                }
                return g2eVar;
            case 6:
                return (byte) 1;
            default:
                p4d.b();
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
