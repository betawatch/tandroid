// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nof extends qsf {
    private static final nof zzb;
    private int zzd;
    private int zze;
    private ysf zzf;
    private ysf zzg;
    private int zzh;

    static {
        nof nofVar = new nof();
        zzb = nofVar;
        qsf.e(nof.class, nofVar);
    }

    public nof() {
        muf mufVar = muf.d;
        this.zzf = mufVar;
        this.zzg = mufVar;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", zrf.x, "zzf", tmf.class, "zzg", tmf.class, "zzh"});
        }
        if (i2 == 3) {
            return new nof();
        }
        if (i2 == 4) {
            return new rmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
