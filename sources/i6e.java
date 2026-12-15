// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class i6e extends xhe {
    private static final i6e zzb;
    private int zzd;
    private String zze = "";

    static {
        i6e i6eVar = new i6e();
        zzb = i6eVar;
        xhe.k(i6e.class, i6eVar);
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new i6e();
        }
        if (i2 == 4) {
            return new z4e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
