// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class klf extends cqf {
    private static final klf zzb;
    private int zzd;
    private String zze = "";
    private kqf zzf;
    private kqf zzg;
    private boolean zzh;

    static {
        klf klfVar = new klf();
        zzb = klfVar;
        cqf.e(klf.class, klfVar);
    }

    public klf() {
        yrf yrfVar = yrf.d;
        this.zzf = yrfVar;
        this.zzg = yrfVar;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", mif.class, "zzg", phf.class, "zzh"});
        }
        if (i2 == 3) {
            return new klf();
        }
        if (i2 == 4) {
            return new dkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
