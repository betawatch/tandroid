// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class q3e extends ffe {
    private static final q3e zzb;
    private int zzd;
    private String zze = "";

    static {
        q3e q3eVar = new q3e();
        zzb = q3eVar;
        ffe.k(q3e.class, q3eVar);
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new q3e();
        }
        if (i2 == 4) {
            return new h2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
