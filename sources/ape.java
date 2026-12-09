// default package

/* loaded from: classes.dex */
public final class ape extends swd {
    private static volatile w6e zzbg;
    private static final ape zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        ape apeVar = new ape();
        zzbiv = apeVar;
        swd.c(ape.class, apeVar);
    }

    public static zoe j() {
        return (zoe) ((qwd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w6e] */
    @Override // swd
    public final Object a(int i) {
        w6e w6eVar;
        switch (lpe.a[i - 1]) {
            case 1:
                return new ape();
            case 2:
                return new zoe(zzbiv);
            case 3:
                return new b8e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                w6e w6eVar2 = zzbg;
                if (w6eVar2 != null) {
                    return w6eVar2;
                }
                synchronized (ape.class) {
                    w6e w6eVar3 = zzbg;
                    w6eVar = w6eVar3;
                    if (w6eVar3 == null) {
                        ?? rwdVar = new rwd();
                        zzbg = rwdVar;
                        w6eVar = rwdVar;
                    }
                }
                return w6eVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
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
