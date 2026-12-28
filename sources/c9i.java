// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c9i extends vgi {
    private static final c9i zzb;
    private int zzd;
    private int zze;

    static {
        c9i c9iVar = new c9i();
        zzb = c9iVar;
        vgi.e(c9i.class, c9iVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", egi.s});
        }
        if (i2 == 3) {
            return new c9i();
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
