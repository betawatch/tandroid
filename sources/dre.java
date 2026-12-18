// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dre extends odf {
    private static final dre zzd;
    private static volatile dmf zze;
    private lff zzc = umf.d;

    static {
        dre dreVar = new dre();
        zzd = dreVar;
        odf.g(dre.class, dreVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new dre();
            case 2:
                return new are(zzd);
            case 3:
                return new smf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", vre.class});
            case 4:
                return zzd;
            case 5:
                dmf dmfVar2 = zze;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (dre.class) {
                    dmf dmfVar3 = zze;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zze = jdfVar;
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
