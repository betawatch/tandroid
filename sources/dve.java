// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dve extends lde {
    private static final dve zzb;

    static {
        dve dveVar = new dve();
        zzb = dveVar;
        lde.k(dve.class, dveVar);
    }

    public static dve n() {
        return zzb;
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new dve();
        }
        if (i2 == 4) {
            return new n0e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
