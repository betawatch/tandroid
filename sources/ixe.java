// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ixe extends rfe {
    private static final ixe zzb;

    static {
        ixe ixeVar = new ixe();
        zzb = ixeVar;
        rfe.k(ixe.class, ixeVar);
    }

    public static ixe n() {
        return zzb;
    }

    @Override // rfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ioe(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new ixe();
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
