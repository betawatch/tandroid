// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class knf extends nuf {
    private static final knf zzb;
    private int zzd;
    private vuf zze = jwf.d;
    private boolean zzf;
    private boolean zzg;
    private long zzh;
    private long zzi;
    private long zzj;

    static {
        knf knfVar = new knf();
        zzb = knfVar;
        nuf.e(knf.class, knfVar);
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u0006ဂ\u0004", new Object[]{"zzd", "zze", nmf.class, "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new knf();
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
