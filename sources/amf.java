// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class amf extends dqf {
    private static final amf zzb;
    private int zzd;
    private int zze;
    private lqf zzf;
    private lqf zzg;
    private int zzh;

    static {
        amf amfVar = new amf();
        zzb = amfVar;
        dqf.e(amf.class, amfVar);
    }

    public amf() {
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
            return new asf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", mpf.x, "zzf", gkf.class, "zzg", gkf.class, "zzh"});
        }
        if (i2 == 3) {
            return new amf();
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
