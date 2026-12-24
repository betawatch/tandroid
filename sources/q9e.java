// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class q9e extends gle {
    private static final q9e zzb;
    private int zzd;
    private String zze = "";

    static {
        q9e q9eVar = new q9e();
        zzb = q9eVar;
        gle.k(q9e.class, q9eVar);
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new q9e();
        }
        if (i2 == 4) {
            return new h8e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
