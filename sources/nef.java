// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nef extends dqf {
    private static final nef zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private lqf zzi;
    private lqf zzj;
    private String zzk;

    static {
        nef nefVar = new nef();
        zzb = nefVar;
        dqf.e(nef.class, nefVar);
    }

    public nef() {
        zrf zrfVar = zrf.d;
        this.zzi = zrfVar;
        this.zzj = zrfVar;
        this.zzk = "";
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", xk7.h, "zzf", "zzg", gl2.r, "zzh", "zzi", gkf.class, "zzj", gkf.class, "zzk"});
        }
        if (i2 == 3) {
            return new nef();
        }
        if (i2 == 4) {
            return new dke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
