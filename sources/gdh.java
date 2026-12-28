// default package

/* loaded from: classes.dex */
public final class gdh extends blg {
    private static volatile evg zzbg;
    private static final gdh zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        gdh gdhVar = new gdh();
        zzbiv = gdhVar;
        blg.c(gdh.class, gdhVar);
    }

    public static fdh j() {
        return (fdh) ((zkg) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [evg, java.lang.Object] */
    @Override // blg
    public final Object a(int i) {
        evg evgVar;
        switch (rdh.a[i - 1]) {
            case 1:
                return new gdh();
            case 2:
                return new fdh(zzbiv);
            case 3:
                return new jwg(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                evg evgVar2 = zzbg;
                if (evgVar2 != null) {
                    return evgVar2;
                }
                synchronized (gdh.class) {
                    evg evgVar3 = zzbg;
                    evgVar = evgVar3;
                    if (evgVar3 == null) {
                        ?? algVar = new alg();
                        zzbg = algVar;
                        evgVar = algVar;
                    }
                }
                return evgVar;
            case 6:
                return (byte) 1;
            default:
                i1g.a();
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
