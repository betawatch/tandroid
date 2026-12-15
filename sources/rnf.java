// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rnf extends luf {
    private static final rnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        rnf rnfVar = new rnf();
        zzb = rnfVar;
        luf.e(rnf.class, rnfVar);
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", zl5.s, "zzf", "zzg", suf.F});
        }
        if (i2 == 3) {
            return new rnf();
        }
        if (i2 == 4) {
            return new loe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = lufVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
