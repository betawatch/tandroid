// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o0g extends h7g {
    private static final o0g zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        o0g o0gVar = new o0g();
        zzb = o0gVar;
        h7g.e(o0g.class, o0gVar);
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", sye.r, "zzf", "zzg", bs5.y});
        }
        if (i2 == 3) {
            return new o0g();
        }
        if (i2 == 4) {
            return new j1f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = h7gVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
