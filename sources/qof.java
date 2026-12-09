// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qof extends qsf {
    private static final qof zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private ysf zzg;
    private ysf zzh;
    private int zzi;

    static {
        qof qofVar = new qof();
        zzb = qofVar;
        qsf.e(qof.class, qofVar);
    }

    public qof() {
        muf mufVar = muf.d;
        this.zzg = mufVar;
        this.zzh = mufVar;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", pl2.y, "zzf", dl5.y, "zzg", dkf.class, "zzh", dkf.class, "zzi", pl2.r});
        }
        if (i2 == 3) {
            return new qof();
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
