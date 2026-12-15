// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bif extends puf {
    private static final tuf zzb = new esd();
    private static final bif zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private suf zzh = quf.d;

    static {
        bif bifVar = new bif();
        zzd = bifVar;
        puf.e(bif.class, bifVar);
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", cff.E});
        }
        if (i2 == 3) {
            return new bif();
        }
        if (i2 == 4) {
            return new poe(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
