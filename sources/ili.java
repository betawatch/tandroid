// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ili extends asi {
    private static final ili zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        ili iliVar = new ili();
        zzb = iliVar;
        asi.e(ili.class, iliVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", ojh.s, "zzf", "zzg", bj5.H});
        }
        if (i2 == 3) {
            return new ili();
        }
        if (i2 == 4) {
            return new fmh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = asiVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
