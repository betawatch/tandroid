// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fre extends odf {
    private static final fre zzl;
    private static volatile dmf zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        fre freVar = new fre();
        zzl = freVar;
        odf.g(fre.class, freVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new fre();
            case 2:
                return new are(zzl);
            case 3:
                return new smf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", cte.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                dmf dmfVar2 = zzm;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (fre.class) {
                    dmf dmfVar3 = zzm;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzm = jdfVar;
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
