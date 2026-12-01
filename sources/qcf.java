// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qcf extends dpf {
    private static final hpf zzb = new smd();
    private static final qcf zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private gpf zzh = epf.d;

    static {
        qcf qcfVar = new qcf();
        zzd = qcfVar;
        dpf.e(qcf.class, qcfVar);
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", r9f.E});
        }
        if (i2 == 3) {
            return new qcf();
        }
        if (i2 == 4) {
            return new eje(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
