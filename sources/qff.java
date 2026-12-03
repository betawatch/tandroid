// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qff extends dqf {
    private static final qff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        qff qffVar = new qff();
        zzb = qffVar;
        dqf.e(qff.class, qffVar);
    }

    public static off l() {
        return (off) zzb.j();
    }

    public static /* synthetic */ void m(qff qffVar, int i) {
        qffVar.zzd |= 2;
        qffVar.zzf = i;
    }

    public static /* synthetic */ void n(qff qffVar, int i) {
        qffVar.zzd |= 4;
        qffVar.zzg = i;
    }

    public static /* synthetic */ void o(qff qffVar, boolean z) {
        qffVar.zzd |= 8;
        qffVar.zzh = z;
    }

    public static /* synthetic */ void p(qff qffVar, int i) {
        qffVar.zze = i - 1;
        qffVar.zzd |= 1;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", gl2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new qff();
        }
        if (i2 == 4) {
            return new off(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
