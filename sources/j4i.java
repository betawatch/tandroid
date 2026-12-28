// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j4i extends vgi {
    private static final zgi zzb = new w9f();
    private static final j4i zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private ygi zzh = wgi.d;

    static {
        j4i j4iVar = new j4i();
        zzd = j4iVar;
        vgi.e(j4i.class, j4iVar);
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", q7i.H});
        }
        if (i2 == 3) {
            return new j4i();
        }
        if (i2 == 4) {
            return new xah(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
