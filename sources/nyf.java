// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nyf extends v4g {
    private static final nyf zzb;
    private int zzd;
    private long zze;
    private b5g zzf;
    private b5g zzg;

    static {
        nyf nyfVar = new nyf();
        zzb = nyfVar;
        v4g.e(nyf.class, nyfVar);
    }

    public nyf() {
        z5g z5gVar = z5g.d;
        this.zzf = z5gVar;
        this.zzg = z5gVar;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new nyf();
        }
        if (i2 == 4) {
            return new vye(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
