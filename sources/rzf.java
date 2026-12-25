// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rzf extends y5g {
    private static final rzf zzb;
    private int zzd;
    private long zze;
    private e6g zzf;
    private e6g zzg;

    static {
        rzf rzfVar = new rzf();
        zzb = rzfVar;
        y5g.e(rzf.class, rzfVar);
    }

    public rzf() {
        c7g c7gVar = c7g.d;
        this.zzf = c7gVar;
        this.zzg = c7gVar;
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new rzf();
        }
        if (i2 == 4) {
            return new a0f(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
