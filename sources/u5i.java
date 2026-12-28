// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u5i extends vgi {
    private static final u5i zzb;
    private int zzd;
    private int zze;

    static {
        u5i u5iVar = new u5i();
        zzb = u5iVar;
        vgi.e(u5i.class, u5iVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", dm5.n});
        }
        if (i2 == 3) {
            return new u5i();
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
