// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gmf extends puf {
    private static final gmf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        gmf gmfVar = new gmf();
        zzb = gmfVar;
        puf.e(gmf.class, gmfVar);
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new gmf();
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
