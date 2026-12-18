// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class byf extends v4g {
    private static final byf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        byf byfVar = new byf();
        zzb = byfVar;
        v4g.e(byf.class, byfVar);
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", ewe.r, "zzf", "zzg", uq5.y});
        }
        if (i2 == 3) {
            return new byf();
        }
        if (i2 == 4) {
            return new vye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = v4gVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
