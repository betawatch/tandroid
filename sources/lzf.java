// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lzf extends h7g {
    private static final lzf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private k7g zzg;
    private k7g zzh;
    private p7g zzi;
    private p7g zzj;
    private int zzk;

    static {
        lzf lzfVar = new lzf();
        zzb = lzfVar;
        h7g.e(lzf.class, lzfVar);
    }

    public lzf() {
        i7g i7gVar = i7g.d;
        this.zzg = i7gVar;
        this.zzh = i7gVar;
        d9g d9gVar = d9g.d;
        this.zzi = d9gVar;
        this.zzj = d9gVar;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", q6g.s, "zzg", "zzh", "zzi", "zzj", "zzk", nu7.n});
        }
        if (i2 == 3) {
            return new lzf();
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
