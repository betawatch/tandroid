// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class enf extends isf {
    private static final enf zzb;
    private int zzd;
    private qsf zze;
    private qsf zzf;
    private tnf zzg;

    static {
        enf enfVar = new enf();
        zzb = enfVar;
        isf.e(enf.class, enfVar);
    }

    public enf() {
        euf eufVar = euf.d;
        this.zze = eufVar;
        this.zzf = eufVar;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", cof.class, "zzf", qjf.class, "zzg"});
        }
        if (i2 == 3) {
            return new enf();
        }
        if (i2 == 4) {
            return new jmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
