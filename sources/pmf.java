// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pmf extends qsf {
    private static final pmf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        pmf pmfVar = new pmf();
        zzb = pmfVar;
        qsf.e(pmf.class, pmfVar);
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new pmf();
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
