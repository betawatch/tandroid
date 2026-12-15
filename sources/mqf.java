// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mqf extends nuf {
    private static final mqf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private vuf zzg;
    private vuf zzh;
    private int zzi;

    static {
        mqf mqfVar = new mqf();
        zzb = mqfVar;
        nuf.e(mqf.class, mqfVar);
    }

    public mqf() {
        jwf jwfVar = jwf.d;
        this.zzg = jwfVar;
        this.zzh = jwfVar;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", bm2.y, "zzf", am5.y, "zzg", zlf.class, "zzh", zlf.class, "zzi", bm2.r});
        }
        if (i2 == 3) {
            return new mqf();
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
