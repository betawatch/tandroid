// default package

/* loaded from: classes.dex */
public final class hoh extends dwg {
    private static volatile g6h zzbg;
    private static final hoh zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        hoh hohVar = new hoh();
        zzbiv = hohVar;
        dwg.c(hoh.class, hohVar);
    }

    public static goh j() {
        return (goh) ((bwg) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g6h, java.lang.Object] */
    @Override // dwg
    public final Object a(int i) {
        g6h g6hVar;
        switch (soh.a[i - 1]) {
            case 1:
                return new hoh();
            case 2:
                return new goh(zzbiv);
            case 3:
                return new k7h(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                g6h g6hVar2 = zzbg;
                if (g6hVar2 != null) {
                    return g6hVar2;
                }
                synchronized (hoh.class) {
                    g6h g6hVar3 = zzbg;
                    g6hVar = g6hVar3;
                    if (g6hVar3 == null) {
                        ?? cwgVar = new cwg();
                        zzbg = cwgVar;
                        g6hVar = cwgVar;
                    }
                }
                return g6hVar;
            case 6:
                return (byte) 1;
            default:
                tag.b();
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
