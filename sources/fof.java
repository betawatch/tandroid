// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fof extends isf {
    private static final fof zzb;
    private int zzd;
    private int zze;
    private qsf zzf;
    private qsf zzg;
    private int zzh;

    static {
        fof fofVar = new fof();
        zzb = fofVar;
        isf.e(fof.class, fofVar);
    }

    public fof() {
        euf eufVar = euf.d;
        this.zzf = eufVar;
        this.zzg = eufVar;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", rrf.x, "zzf", lmf.class, "zzg", lmf.class, "zzh"});
        }
        if (i2 == 3) {
            return new fof();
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
