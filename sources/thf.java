// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class thf extends jte {
    private static final thf zzb;
    private int zzd;
    private int zze;

    static {
        thf thfVar = new thf();
        zzb = thfVar;
        jte.k(thf.class, thfVar);
    }

    public static thf n() {
        return zzb;
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", fie.i});
        }
        if (i2 == 3) {
            return new thf();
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
