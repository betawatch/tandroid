// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hlf extends puf {
    private static final hlf zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        hlf hlfVar = new hlf();
        zzb = hlfVar;
        puf.e(hlf.class, hlfVar);
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new hlf();
        }
        if (i2 == 4) {
            return new poe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
