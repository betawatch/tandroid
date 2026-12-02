// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
