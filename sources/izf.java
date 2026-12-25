// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class izf extends y5g {
    private static final izf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        izf izfVar = new izf();
        zzb = izfVar;
        y5g.e(izf.class, izfVar);
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new izf();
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
