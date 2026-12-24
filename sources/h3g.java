// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h3g extends h7g {
    private static final h3g zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private p7g zzg;
    private p7g zzh;
    private int zzi;

    static {
        h3g h3gVar = new h3g();
        zzb = h3gVar;
        h7g.e(h3g.class, h3gVar);
    }

    public h3g() {
        d9g d9gVar = d9g.d;
        this.zzg = d9gVar;
        this.zzh = d9gVar;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", nu7.x, "zzf", sye.x, "zzg", uyf.class, "zzh", uyf.class, "zzi", nu7.n});
        }
        if (i2 == 3) {
            return new h3g();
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
