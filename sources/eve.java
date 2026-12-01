// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eve extends lce {
    private static final eve zzb;
    private int zzd;
    private int zzf;
    private nte zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private fde zzg = qce.e;
    private jde zzh = xke.e;

    static {
        eve eveVar = new eve();
        zzb = eveVar;
        lce.k(eve.class, eveVar);
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", g1e.f, "zzg", g1e.e, "zzh", sze.class, "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new eve();
        }
        if (i2 == 4) {
            return new mzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
