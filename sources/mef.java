// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mef extends cqf {
    private static final mef zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private kqf zzi;
    private kqf zzj;
    private String zzk;

    static {
        mef mefVar = new mef();
        zzb = mefVar;
        cqf.e(mef.class, mefVar);
    }

    public mef() {
        yrf yrfVar = yrf.d;
        this.zzi = yrfVar;
        this.zzj = yrfVar;
        this.zzk = "";
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", xk7.h, "zzf", "zzg", hl2.r, "zzh", "zzi", fkf.class, "zzj", fkf.class, "zzk"});
        }
        if (i2 == 3) {
            return new mef();
        }
        if (i2 == 4) {
            return new cke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
