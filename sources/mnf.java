// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mnf extends qsf {
    private static final mnf zzb;
    private int zzd;
    private ysf zze;
    private ysf zzf;
    private bof zzg;

    static {
        mnf mnfVar = new mnf();
        zzb = mnfVar;
        qsf.e(mnf.class, mnfVar);
    }

    public mnf() {
        muf mufVar = muf.d;
        this.zze = mufVar;
        this.zzf = mufVar;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", kof.class, "zzf", yjf.class, "zzg"});
        }
        if (i2 == 3) {
            return new mnf();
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
