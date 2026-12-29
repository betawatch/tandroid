// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rfi extends pki {
    private static final rfi zzb;
    private int zzd;
    private cci zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private xki zzk = lmi.d;

    static {
        rfi rfiVar = new rfi();
        zzb = rfiVar;
        pki.e(rfi.class, rfiVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007\u001b", new Object[]{"zzd", "zze", "zzf", d8i.x, "zzg", d5i.x, "zzh", lo7.n, "zzi", ll2.n, "zzj", "zzk", cci.class});
        }
        if (i2 == 3) {
            return new rfi();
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
