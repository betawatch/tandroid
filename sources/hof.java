// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hof extends puf {
    private static final hof zzb;
    private int zzd;
    private long zze;
    private vuf zzf;
    private vuf zzg;

    static {
        hof hofVar = new hof();
        zzb = hofVar;
        puf.e(hof.class, hofVar);
    }

    public hof() {
        tvf tvfVar = tvf.d;
        this.zzf = tvfVar;
        this.zzg = tvfVar;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new hof();
        }
        if (i2 == 4) {
            return new poe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
