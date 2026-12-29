// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ggi extends pki {
    private static final ggi zzb;
    private int zzd;
    private String zze = "";

    static {
        ggi ggiVar = new ggi();
        zzb = ggiVar;
        pki.e(ggi.class, ggiVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ggi();
        }
        if (i2 == 4) {
            return new pei(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
