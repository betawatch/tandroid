// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fof extends nuf {
    private static final fof zzb;
    private int zzd;
    private long zze;
    private tuf zzf;
    private tuf zzg;

    static {
        fof fofVar = new fof();
        zzb = fofVar;
        nuf.e(fof.class, fofVar);
    }

    public fof() {
        rvf rvfVar = rvf.d;
        this.zzf = rvfVar;
        this.zzg = rvfVar;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new fof();
        }
        if (i2 == 4) {
            return new noe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
