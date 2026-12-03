// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class llf extends dqf {
    private static final llf zzb;
    private int zzd;
    private String zze = "";
    private lqf zzf;
    private lqf zzg;
    private boolean zzh;

    static {
        llf llfVar = new llf();
        zzb = llfVar;
        dqf.e(llf.class, llfVar);
    }

    public llf() {
        zrf zrfVar = zrf.d;
        this.zzf = zrfVar;
        this.zzg = zrfVar;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", nif.class, "zzg", qhf.class, "zzh"});
        }
        if (i2 == 3) {
            return new llf();
        }
        if (i2 == 4) {
            return new ekf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
