// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qlf extends xrf {
    private static final qlf zzb;
    private int zzd;
    private long zze;
    private dsf zzf;
    private dsf zzg;

    static {
        qlf qlfVar = new qlf();
        zzb = qlfVar;
        xrf.e(qlf.class, qlfVar);
    }

    public qlf() {
        btf btfVar = btf.d;
        this.zzf = btfVar;
        this.zzg = btfVar;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new qlf();
        }
        if (i2 == 4) {
            return new xle(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
