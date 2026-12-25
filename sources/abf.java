// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class abf extends jte {
    private static final abf zzb;

    static {
        abf abfVar = new abf();
        zzb = abfVar;
        jte.k(abf.class, abfVar);
    }

    public static abf n() {
        return zzb;
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new abf();
        }
        if (i2 == 4) {
            return new lge(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
