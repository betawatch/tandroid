// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class thf extends umf {
    private static final thf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        thf thfVar = new thf();
        zzb = thfVar;
        umf.e(thf.class, thfVar);
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            jh5 jh5Var = jh5.w;
            return new rof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", jh5Var, "zzf", jh5Var});
        }
        if (i2 == 3) {
            return new thf();
        }
        if (i2 == 4) {
            return new vgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
