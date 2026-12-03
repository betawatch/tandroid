// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mff extends dqf {
    private static final mff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        mff mffVar = new mff();
        zzb = mffVar;
        dqf.e(mff.class, mffVar);
    }

    public static kff l() {
        return (kff) zzb.j();
    }

    public static /* synthetic */ void m(mff mffVar, int i) {
        mffVar.zzd |= 2;
        mffVar.zzf = i;
    }

    public static /* synthetic */ void n(mff mffVar, int i) {
        mffVar.zzd |= 4;
        mffVar.zzg = i;
    }

    public static /* synthetic */ void o(mff mffVar, int i) {
        mffVar.zzd |= 8;
        mffVar.zzh = i;
    }

    public static /* synthetic */ void p(mff mffVar, int i) {
        mffVar.zzd |= 16;
        mffVar.zzi = i;
    }

    public static /* synthetic */ void q(mff mffVar, int i) {
        mffVar.zze = i - 1;
        mffVar.zzd |= 1;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", kqf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new mff();
        }
        if (i2 == 4) {
            return new kff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
