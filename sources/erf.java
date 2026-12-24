// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class erf extends xxf {
    private static final erf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        erf erfVar = new erf();
        zzb = erfVar;
        xxf.e(erf.class, erfVar);
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", nm5.s, "zzf", "zzg", eyf.F});
        }
        if (i2 == 3) {
            return new erf();
        }
        if (i2 == 4) {
            return new xre(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = xxfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
