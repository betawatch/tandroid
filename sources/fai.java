// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fai extends vgi {
    private static final fai zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        fai faiVar = new fai();
        zzb = faiVar;
        vgi.e(fai.class, faiVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new fai();
        }
        if (i2 == 4) {
            return new xah(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
