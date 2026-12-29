// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lbi extends pki {
    private static final lbi zzb;
    private int zzd;
    private long zzf;
    private long zzg;
    private int zzi;
    private boolean zzj;
    private long zzl;
    private long zzm;
    private String zze = "";
    private xki zzh = lmi.d;
    private String zzk = "";

    static {
        lbi lbiVar = new lbi();
        zzb = lbiVar;
        pki.e(lbi.class, lbiVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004\u001b\u0005င\u0003\u0006ဇ\u0004\u0007ဈ\u0005\bဂ\u0006\tဂ\u0007", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", ibi.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new lbi();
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
