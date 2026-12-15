// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ipf extends nuf {
    private static final ipf zzb;
    private int zzd;
    private vuf zze;
    private vuf zzf;
    private xpf zzg;

    static {
        ipf ipfVar = new ipf();
        zzb = ipfVar;
        nuf.e(ipf.class, ipfVar);
    }

    public ipf() {
        jwf jwfVar = jwf.d;
        this.zze = jwfVar;
        this.zzf = jwfVar;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", gqf.class, "zzf", ulf.class, "zzg"});
        }
        if (i2 == 3) {
            return new ipf();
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
