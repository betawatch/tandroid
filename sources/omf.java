// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class omf extends luf {
    private static final omf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private ouf zzg;
    private ouf zzh;
    private tuf zzi;
    private tuf zzj;
    private int zzk;

    static {
        omf omfVar = new omf();
        zzb = omfVar;
        luf.e(omf.class, omfVar);
    }

    public omf() {
        muf mufVar = muf.d;
        this.zzg = mufVar;
        this.zzh = mufVar;
        hwf hwfVar = hwf.d;
        this.zzi = hwfVar;
        this.zzj = hwfVar;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", yhf.s, "zzg", "zzh", "zzi", "zzj", "zzk", bm2.r});
        }
        if (i2 == 3) {
            return new omf();
        }
        if (i2 == 4) {
            return new loe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
