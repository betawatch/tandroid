// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mkf extends nuf {
    private static final mkf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        mkf mkfVar = new mkf();
        zzb = mkfVar;
        nuf.e(mkf.class, mkfVar);
    }

    public static kkf l() {
        return (kkf) zzb.j();
    }

    public static /* synthetic */ void m(mkf mkfVar, int i) {
        mkfVar.zzd |= 2;
        mkfVar.zzf = i;
    }

    public static /* synthetic */ void n(mkf mkfVar, int i) {
        mkfVar.zze = i - 1;
        mkfVar.zzd |= 1;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", glf.y, "zzf"});
        }
        if (i2 == 3) {
            return new mkf();
        }
        if (i2 == 4) {
            return new kkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
