// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qfi extends asi {
    private static final esi zzb = new ulf();
    private static final qfi zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private dsi zzh = bsi.d;

    static {
        qfi qfiVar = new qfi();
        zzd = qfiVar;
        asi.e(qfi.class, qfiVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", wii.H});
        }
        if (i2 == 3) {
            return new qfi();
        }
        if (i2 == 4) {
            return new fmh(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
