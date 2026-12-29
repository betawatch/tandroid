// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mci extends pki {
    private static final mci zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private eei zzi;
    private int zzj;
    private boolean zzk;

    static {
        mci mciVar = new mci();
        zzb = mciVar;
        pki.e(mci.class, mciVar);
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", lo7.n, "zzg", d8i.s, "zzh", wki.n, "zzi", "zzj", d5i.s, "zzk"});
        }
        if (i2 == 3) {
            return new mci();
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
