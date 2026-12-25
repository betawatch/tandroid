// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uhe extends jte {
    private static final uhe zzb;
    private int zzd;
    private String zze = "";

    static {
        uhe uheVar = new uhe();
        zzb = uheVar;
        jte.k(uhe.class, uheVar);
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new uhe();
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
