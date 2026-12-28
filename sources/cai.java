// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cai extends vgi {
    private static final cai zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        cai caiVar = new cai();
        zzb = caiVar;
        vgi.e(cai.class, caiVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", g8h.r, "zzf", "zzg", dm5.H});
        }
        if (i2 == 3) {
            return new cai();
        }
        if (i2 == 4) {
            return new xah(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = vgiVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
