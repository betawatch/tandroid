// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pcf extends cpf {
    private static final gpf zzb = new rmd();
    private static final pcf zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private fpf zzh = dpf.d;

    static {
        pcf pcfVar = new pcf();
        zzd = pcfVar;
        cpf.e(pcf.class, pcfVar);
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", q9f.E});
        }
        if (i2 == 3) {
            return new pcf();
        }
        if (i2 == 4) {
            return new dje(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
