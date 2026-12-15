// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class upf extends nuf {
    private static final upf zzb;
    private int zzd;
    private String zze = "";
    private vuf zzf;
    private vuf zzg;
    private boolean zzh;

    static {
        upf upfVar = new upf();
        zzb = upfVar;
        nuf.e(upf.class, upfVar);
    }

    public upf() {
        jwf jwfVar = jwf.d;
        this.zzf = jwfVar;
        this.zzg = jwfVar;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", wmf.class, "zzg", zlf.class, "zzh"});
        }
        if (i2 == 3) {
            return new upf();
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
