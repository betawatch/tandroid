// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lki extends asi {
    private static final lki zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        lki lkiVar = new lki();
        zzb = lkiVar;
        asi.e(lki.class, lkiVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", jri.s, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new lki();
        }
        if (i2 == 4) {
            return new fmh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
