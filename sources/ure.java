// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ure extends odf {
    private static final ure zzf;
    private static volatile dmf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ure ureVar = new ure();
        zzf = ureVar;
        odf.g(ure.class, ureVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new ure();
            case 2:
                return new are(zzf);
            case 3:
                return new smf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                dmf dmfVar2 = zzg;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (ure.class) {
                    dmf dmfVar3 = zzg;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzg = jdfVar;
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
