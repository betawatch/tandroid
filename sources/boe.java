// default package

/* loaded from: classes.dex */
public final class boe extends uvd {
    private static volatile y5e zzbg;
    private static final boe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        boe boeVar = new boe();
        zzbiv = boeVar;
        uvd.c(boe.class, boeVar);
    }

    public static aoe j() {
        return (aoe) ((svd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, y5e] */
    @Override // uvd
    public final Object a(int i) {
        y5e y5eVar;
        switch (moe.a[i - 1]) {
            case 1:
                return new boe();
            case 2:
                return new aoe(zzbiv);
            case 3:
                return new d7e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                y5e y5eVar2 = zzbg;
                if (y5eVar2 != null) {
                    return y5eVar2;
                }
                synchronized (boe.class) {
                    y5e y5eVar3 = zzbg;
                    y5eVar = y5eVar3;
                    if (y5eVar3 == null) {
                        ?? tvdVar = new tvd();
                        zzbg = tvdVar;
                        y5eVar = tvdVar;
                    }
                }
                return y5eVar;
            case 6:
                return (byte) 1;
            default:
                b8d.b();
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
