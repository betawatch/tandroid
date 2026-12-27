// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t0h extends jcg {
    private static final t0h zzb;
    private int zzd;
    private int zze;

    static {
        t0h t0hVar = new t0h();
        zzb = t0hVar;
        jcg.k(t0h.class, t0hVar);
    }

    public static t0h n() {
        return zzb;
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", f1g.i});
        }
        if (i2 == 3) {
            return new t0h();
        }
        if (i2 == 4) {
            return new lzf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
