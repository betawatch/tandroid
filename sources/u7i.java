// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u7i extends vgi {
    private static final u7i zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        u7i u7iVar = new u7i();
        zzb = u7iVar;
        vgi.e(u7i.class, u7iVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", egi.r, "zzf", k4i.r});
        }
        if (i2 == 3) {
            return new u7i();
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
