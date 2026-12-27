// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i2h extends ydg {
    private static final i2h zzb;
    private int zzd;
    private int zze;

    static {
        i2h i2hVar = new i2h();
        zzb = i2hVar;
        ydg.k(i2h.class, i2hVar);
    }

    public static i2h n() {
        return zzb;
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", u2g.i});
        }
        if (i2 == 3) {
            return new i2h();
        }
        if (i2 == 4) {
            return new a1g(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
