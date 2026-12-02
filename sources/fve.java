// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class fve extends mce {
    private static final fve zzb;
    private int zzd;
    private int zzf;
    private ote zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private gde zzg = rce.e;
    private kde zzh = yke.e;

    static {
        fve fveVar = new fve();
        zzb = fveVar;
        mce.k(fve.class, fveVar);
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", h1e.f, "zzg", h1e.e, "zzh", tze.class, "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new fve();
        }
        if (i2 == 4) {
            return new nzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
