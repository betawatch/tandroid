// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class plf extends isf {
    private static final plf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        plf plfVar = new plf();
        zzb = plfVar;
        isf.e(plf.class, plfVar);
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", cl5.s, "zzf", "zzg", psf.F});
        }
        if (i2 == 3) {
            return new plf();
        }
        if (i2 == 4) {
            return new ime(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = isfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
