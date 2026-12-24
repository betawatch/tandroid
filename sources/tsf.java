// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tsf extends xxf {
    private static final tsf zzb;
    private int zzd;
    private fyf zze;
    private fyf zzf;
    private itf zzg;

    static {
        tsf tsfVar = new tsf();
        zzb = tsfVar;
        xxf.e(tsf.class, tsfVar);
    }

    public tsf() {
        tzf tzfVar = tzf.d;
        this.zze = tzfVar;
        this.zzf = tzfVar;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", rtf.class, "zzf", fpf.class, "zzg"});
        }
        if (i2 == 3) {
            return new tsf();
        }
        if (i2 == 4) {
            return new yrf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
