// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class iof extends isf {
    private static final iof zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private qsf zzg;
    private qsf zzh;
    private int zzi;

    static {
        iof iofVar = new iof();
        zzb = iofVar;
        isf.e(iof.class, iofVar);
    }

    public iof() {
        euf eufVar = euf.d;
        this.zzg = eufVar;
        this.zzh = eufVar;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", pl2.y, "zzf", cl5.y, "zzg", vjf.class, "zzh", vjf.class, "zzi", pl2.r});
        }
        if (i2 == 3) {
            return new iof();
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
