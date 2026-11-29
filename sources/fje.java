// default package

/* loaded from: classes.dex */
public final class fje extends vqd {
    private static volatile a1e zzbg;
    private static final fje zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        fje fjeVar = new fje();
        zzbiv = fjeVar;
        vqd.c(fje.class, fjeVar);
    }

    public static eje j() {
        return (eje) ((tqd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a1e, java.lang.Object] */
    @Override // vqd
    public final Object a(int i) {
        a1e a1eVar;
        switch (qje.a[i - 1]) {
            case 1:
                return new fje();
            case 2:
                return new eje(zzbiv);
            case 3:
                return new f2e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                a1e a1eVar2 = zzbg;
                if (a1eVar2 != null) {
                    return a1eVar2;
                }
                synchronized (fje.class) {
                    a1e a1eVar3 = zzbg;
                    a1eVar = a1eVar3;
                    if (a1eVar3 == null) {
                        ?? uqdVar = new uqd();
                        zzbg = uqdVar;
                        a1eVar = uqdVar;
                    }
                }
                return a1eVar;
            case 6:
                return (byte) 1;
            default:
                w3d.b();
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
