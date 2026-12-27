// default package

/* loaded from: classes.dex */
public final class klg extends ftf {
    private static volatile i3g zzbg;
    private static final klg zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        klg klgVar = new klg();
        zzbiv = klgVar;
        ftf.c(klg.class, klgVar);
    }

    public static jlg j() {
        return (jlg) ((dtf) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i3g, java.lang.Object] */
    @Override // ftf
    public final Object a(int i) {
        i3g i3gVar;
        switch (vlg.a[i - 1]) {
            case 1:
                return new klg();
            case 2:
                return new jlg(zzbiv);
            case 3:
                return new n4g(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                i3g i3gVar2 = zzbg;
                if (i3gVar2 != null) {
                    return i3gVar2;
                }
                synchronized (klg.class) {
                    i3g i3gVar3 = zzbg;
                    i3gVar = i3gVar3;
                    if (i3gVar3 == null) {
                        ?? etfVar = new etf();
                        zzbg = etfVar;
                        i3gVar = etfVar;
                    }
                }
                return i3gVar;
            case 6:
                return (byte) 1;
            default:
                j9f.a();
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
