// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tnf extends nuf {
    private static final tnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        tnf tnfVar = new tnf();
        zzb = tnfVar;
        nuf.e(tnf.class, tnfVar);
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", am5.s, "zzf", "zzg", uuf.F});
        }
        if (i2 == 3) {
            return new tnf();
        }
        if (i2 == 4) {
            return new noe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = nufVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
