// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ufi extends pki {
    private static final ufi zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private xki zzg = lmi.d;

    static {
        ufi ufiVar = new ufi();
        zzb = ufiVar;
        pki.e(ufi.class, ufiVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", xfi.class});
        }
        if (i2 == 3) {
            return new ufi();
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
