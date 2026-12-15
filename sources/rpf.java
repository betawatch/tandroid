// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rpf extends nuf {
    private static final rpf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private vuf zzg = jwf.d;

    static {
        rpf rpfVar = new rpf();
        zzb = rpfVar;
        nuf.e(rpf.class, rpfVar);
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", upf.class});
        }
        if (i2 == 3) {
            return new rpf();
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
