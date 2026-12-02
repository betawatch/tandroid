// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dmf extends dqf {
    private static final dmf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private lqf zzg;
    private lqf zzh;
    private int zzi;

    static {
        dmf dmfVar = new dmf();
        zzb = dmfVar;
        dqf.e(dmf.class, dmfVar);
    }

    public dmf() {
        zrf zrfVar = zrf.d;
        this.zzg = zrfVar;
        this.zzh = zrfVar;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", gl2.y, "zzf", kj5.y, "zzg", qhf.class, "zzh", qhf.class, "zzi", gl2.r});
        }
        if (i2 == 3) {
            return new dmf();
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
