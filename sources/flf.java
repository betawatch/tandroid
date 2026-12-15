// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class flf extends nuf {
    private static final flf zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        flf flfVar = new flf();
        zzb = flfVar;
        nuf.e(flf.class, flfVar);
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new flf();
        }
        if (i2 == 4) {
            return new noe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
