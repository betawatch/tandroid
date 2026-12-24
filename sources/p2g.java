// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p2g extends h7g {
    private static final p2g zzb;
    private int zzd;
    private String zze = "";
    private p7g zzf;
    private p7g zzg;
    private boolean zzh;

    static {
        p2g p2gVar = new p2g();
        zzb = p2gVar;
        h7g.e(p2g.class, p2gVar);
    }

    public p2g() {
        d9g d9gVar = d9g.d;
        this.zzf = d9gVar;
        this.zzg = d9gVar;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", rzf.class, "zzg", uyf.class, "zzh"});
        }
        if (i2 == 3) {
            return new p2g();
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
