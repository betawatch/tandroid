// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ubi extends vgi {
    private static final ubi zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ubi ubiVar = new ubi();
        zzb = ubiVar;
        vgi.e(ubi.class, ubiVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            g8h g8hVar = g8h.s;
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", g8hVar, "zzf", g8hVar});
        }
        if (i2 == 3) {
            return new ubi();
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
