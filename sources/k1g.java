// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k1g extends h7g {
    private static final k1g zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        k1g k1gVar = new k1g();
        zzb = k1gVar;
        h7g.e(k1g.class, k1gVar);
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new k1g();
        }
        if (i2 == 4) {
            return new i1g(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
