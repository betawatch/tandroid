// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class byf extends h7g {
    private static final byf zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        byf byfVar = new byf();
        zzb = byfVar;
        h7g.e(byf.class, byfVar);
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new byf();
        }
        if (i2 == 4) {
            return new j1f(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
