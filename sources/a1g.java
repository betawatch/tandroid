// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a1g extends h7g {
    private static final a1g zzb;
    private int zzd;
    private long zze;
    private n7g zzf;
    private n7g zzg;

    static {
        a1g a1gVar = new a1g();
        zzb = a1gVar;
        h7g.e(a1g.class, a1gVar);
    }

    public a1g() {
        l8g l8gVar = l8g.d;
        this.zzf = l8gVar;
        this.zzg = l8gVar;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new a1g();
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
