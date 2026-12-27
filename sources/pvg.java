// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pvg extends ydg {
    private static final pvg zzb;

    static {
        pvg pvgVar = new pvg();
        zzb = pvgVar;
        ydg.k(pvg.class, pvgVar);
    }

    public static pvg n() {
        return zzb;
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new pvg();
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
