// default package

/* loaded from: classes.dex */
public final class lqe extends dyd {
    private static volatile h8e zzbg;
    private static final lqe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        lqe lqeVar = new lqe();
        zzbiv = lqeVar;
        dyd.c(lqe.class, lqeVar);
    }

    public static kqe j() {
        return (kqe) ((byd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [h8e, java.lang.Object] */
    @Override // dyd
    public final Object a(int i) {
        h8e h8eVar;
        switch (wqe.a[i - 1]) {
            case 1:
                return new lqe();
            case 2:
                return new kqe(zzbiv);
            case 3:
                return new m9e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                h8e h8eVar2 = zzbg;
                if (h8eVar2 != null) {
                    return h8eVar2;
                }
                synchronized (lqe.class) {
                    h8e h8eVar3 = zzbg;
                    h8eVar = h8eVar3;
                    if (h8eVar3 == null) {
                        ?? cydVar = new cyd();
                        zzbg = cydVar;
                        h8eVar = cydVar;
                    }
                }
                return h8eVar;
            case 6:
                return (byte) 1;
            default:
                oad.b();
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
