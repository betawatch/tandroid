// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ahf extends qsf {
    private static final ahf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private ysf zzi;
    private ysf zzj;
    private String zzk;

    static {
        ahf ahfVar = new ahf();
        zzb = ahfVar;
        qsf.e(ahf.class, ahfVar);
    }

    public ahf() {
        muf mufVar = muf.d;
        this.zzi = mufVar;
        this.zzj = mufVar;
        this.zzk = "";
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", um7.h, "zzf", "zzg", pl2.r, "zzh", "zzi", tmf.class, "zzj", tmf.class, "zzk"});
        }
        if (i2 == 3) {
            return new ahf();
        }
        if (i2 == 4) {
            return new qme(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
