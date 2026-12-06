// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mof extends xrf {
    private static final mof zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private nof zzh;

    static {
        mof mofVar = new mof();
        zzb = mofVar;
        xrf.e(mof.class, mofVar);
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new mof();
        }
        if (i2 == 4) {
            return new ylf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
