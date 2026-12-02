// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class clf extends dqf {
    private static final clf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        clf clfVar = new clf();
        zzb = clfVar;
        dqf.e(clf.class, clfVar);
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            kj5 kj5Var = kj5.w;
            return new asf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", kj5Var, "zzf", kj5Var});
        }
        if (i2 == 3) {
            return new clf();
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
