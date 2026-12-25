// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b0g extends y5g {
    private static final b0g zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        b0g b0gVar = new b0g();
        zzb = b0gVar;
        y5g.e(b0g.class, b0gVar);
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new b0g();
        }
        if (i2 == 4) {
            return new zzf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
