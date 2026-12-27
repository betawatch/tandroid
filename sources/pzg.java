// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pzg extends ydg {
    private static final pzg zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        pzg pzgVar = new pzg();
        zzb = pzgVar;
        ydg.k(pzg.class, pzgVar);
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", u2g.h, "zzf"});
        }
        if (i2 == 3) {
            return new pzg();
        }
        if (i2 == 4) {
            return new a1g(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
