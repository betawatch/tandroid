// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sgf extends isf {
    private static final sgf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private qsf zzi;
    private qsf zzj;
    private String zzk;

    static {
        sgf sgfVar = new sgf();
        zzb = sgfVar;
        isf.e(sgf.class, sgfVar);
    }

    public sgf() {
        euf eufVar = euf.d;
        this.zzi = eufVar;
        this.zzj = eufVar;
        this.zzk = "";
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", hm7.h, "zzf", "zzg", pl2.r, "zzh", "zzi", lmf.class, "zzj", lmf.class, "zzk"});
        }
        if (i2 == 3) {
            return new sgf();
        }
        if (i2 == 4) {
            return new ime(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
