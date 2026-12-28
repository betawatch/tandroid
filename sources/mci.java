// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mci extends vgi {
    private static final mci zzb;
    private int zzd;
    private String zze = "";

    static {
        mci mciVar = new mci();
        zzb = mciVar;
        vgi.e(mci.class, mciVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new mci();
        }
        if (i2 == 4) {
            return new wai(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
