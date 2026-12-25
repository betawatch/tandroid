// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p1g extends y5g {
    private static final p1g zzb;
    private int zzd;
    private String zze = "";

    static {
        p1g p1gVar = new p1g();
        zzb = p1gVar;
        y5g.e(p1g.class, p1gVar);
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new p1g();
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
