// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ghf extends isf {
    private static final ghf zzb;
    private int zzd;
    private int zze;

    static {
        ghf ghfVar = new ghf();
        zzb = ghfVar;
        isf.e(ghf.class, ghfVar);
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", psf.r});
        }
        if (i2 == 3) {
            return new ghf();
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
