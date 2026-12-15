// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class npf extends puf {
    private static final npf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        npf npfVar = new npf();
        zzb = npfVar;
        puf.e(npf.class, npfVar);
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            cm5 cm5Var = cm5.w;
            return new mwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", cm5Var, "zzf", cm5Var});
        }
        if (i2 == 3) {
            return new npf();
        }
        if (i2 == 4) {
            return new pof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
