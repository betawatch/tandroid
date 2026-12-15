// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lpf extends nuf {
    private static final lpf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        lpf lpfVar = new lpf();
        zzb = lpfVar;
        nuf.e(lpf.class, lpfVar);
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            am5 am5Var = am5.w;
            return new kwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", am5Var, "zzf", am5Var});
        }
        if (i2 == 3) {
            return new lpf();
        }
        if (i2 == 4) {
            return new nof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
