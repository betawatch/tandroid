// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cre extends odf {
    private static final cre zzg;
    private static volatile dmf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        cre creVar = new cre();
        zzg = creVar;
        odf.g(cre.class, creVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new cre();
            case 2:
                return new are(zzg);
            case 3:
                return new smf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", cte.h, "zze", cte.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                dmf dmfVar2 = zzh;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (cre.class) {
                    dmf dmfVar3 = zzh;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzh = jdfVar;
                        dmfVar = jdfVar;
                    }
                }
                return dmfVar;
            case 6:
                return (byte) 1;
            default:
                hpd.a();
            case 7:
                return null;
        }
    }
}
