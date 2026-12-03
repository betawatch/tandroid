// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pdf extends cqf {
    private static final gqf zzb = new rnd();
    private static final pdf zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private fqf zzh = dqf.d;

    static {
        pdf pdfVar = new pdf();
        zzd = pdfVar;
        cqf.e(pdf.class, pdfVar);
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", qaf.E});
        }
        if (i2 == 3) {
            return new pdf();
        }
        if (i2 == 4) {
            return new cke(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
