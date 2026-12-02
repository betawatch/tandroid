// default package

/* loaded from: classes.dex */
public final class nme extends fud {
    private static volatile j4e zzbg;
    private static final nme zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        nme nmeVar = new nme();
        zzbiv = nmeVar;
        fud.c(nme.class, nmeVar);
    }

    public static mme j() {
        return (mme) ((dud) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j4e, java.lang.Object] */
    @Override // fud
    public final Object a(int i) {
        j4e j4eVar;
        switch (yme.a[i - 1]) {
            case 1:
                return new nme();
            case 2:
                return new mme(zzbiv);
            case 3:
                return new o5e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                j4e j4eVar2 = zzbg;
                if (j4eVar2 != null) {
                    return j4eVar2;
                }
                synchronized (nme.class) {
                    j4e j4eVar3 = zzbg;
                    j4eVar = j4eVar3;
                    if (j4eVar3 == null) {
                        ?? eudVar = new eud();
                        zzbg = eudVar;
                        j4eVar = eudVar;
                    }
                }
                return j4eVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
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
