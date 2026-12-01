// default package

/* loaded from: classes.dex */
public final class ole extends gtd {
    private static volatile j3e zzbg;
    private static final ole zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        ole oleVar = new ole();
        zzbiv = oleVar;
        gtd.c(ole.class, oleVar);
    }

    public static nle j() {
        return (nle) ((etd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j3e, java.lang.Object] */
    @Override // gtd
    public final Object a(int i) {
        j3e j3eVar;
        switch (zle.a[i - 1]) {
            case 1:
                return new ole();
            case 2:
                return new nle(zzbiv);
            case 3:
                return new p4e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                j3e j3eVar2 = zzbg;
                if (j3eVar2 != null) {
                    return j3eVar2;
                }
                synchronized (ole.class) {
                    j3e j3eVar3 = zzbg;
                    j3eVar = j3eVar3;
                    if (j3eVar3 == null) {
                        ?? ftdVar = new ftd();
                        zzbg = ftdVar;
                        j3eVar = ftdVar;
                    }
                }
                return j3eVar;
            case 6:
                return (byte) 1;
            default:
                u5d.b();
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
