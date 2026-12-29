// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sdi extends pki {
    private static final sdi zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        sdi sdiVar = new sdi();
        zzb = sdiVar;
        pki.e(sdi.class, sdiVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", fm5.r, "zzf"});
        }
        if (i2 == 3) {
            return new sdi();
        }
        if (i2 == 4) {
            return new reh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
