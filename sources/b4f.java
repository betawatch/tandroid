// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b4f extends rfe {
    private static final b4f zzb;
    private int zzd;
    private int zze;

    static {
        b4f b4fVar = new b4f();
        zzb = b4fVar;
        rfe.k(b4f.class, b4fVar);
    }

    public static b4f n() {
        return zzb;
    }

    @Override // rfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ioe(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", n4e.i});
        }
        if (i2 == 3) {
            return new b4f();
        }
        if (i2 == 4) {
            return new t2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
