// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ilf extends dqf {
    private static final ilf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private lqf zzg = zrf.d;

    static {
        ilf ilfVar = new ilf();
        zzb = ilfVar;
        dqf.e(ilf.class, ilfVar);
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", llf.class});
        }
        if (i2 == 3) {
            return new ilf();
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
