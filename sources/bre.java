// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bre extends odf {
    private static final wef zzd = new l2d((byte) 3);
    private static final bre zze;
    private static volatile dmf zzf;
    private aff zzc = odf.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [l2d, wef] */
    static {
        bre breVar = new bre();
        zze = breVar;
        odf.g(bre.class, breVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new bre();
            case 2:
                return new are(zze);
            case 3:
                return new smf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", cte.h});
            case 4:
                return zze;
            case 5:
                dmf dmfVar2 = zzf;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (bre.class) {
                    dmf dmfVar3 = zzf;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzf = jdfVar;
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
