// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tre extends odf {
    private static final tre zzj;
    private static volatile dmf zzk;
    private int zzc;
    private long zze;
    private zqe zzf;
    private mre zzh;
    private bre zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        tre treVar = new tre();
        zzj = treVar;
        odf.g(tre.class, treVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new tre();
            case 2:
                return new are(zzj);
            case 3:
                return new smf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                dmf dmfVar2 = zzk;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (tre.class) {
                    dmf dmfVar3 = zzk;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzk = jdfVar;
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
