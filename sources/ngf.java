// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ngf extends umf {
    private static final ngf zzb;
    private int zzd;
    private long zze;
    private anf zzf;
    private anf zzg;

    static {
        ngf ngfVar = new ngf();
        zzb = ngfVar;
        umf.e(ngf.class, ngfVar);
    }

    public ngf() {
        ynf ynfVar = ynf.d;
        this.zzf = ynfVar;
        this.zzg = ynfVar;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ngf();
        }
        if (i2 == 4) {
            return new vge(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
