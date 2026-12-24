// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rte extends bgf {
    private static final rte zzg;
    private static volatile qof zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        rte rteVar = new rte();
        zzg = rteVar;
        bgf.g(rte.class, rteVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new rte();
            case 2:
                return new pte(zzg);
            case 3:
                return new fpf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", rve.h, "zze", rve.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                qof qofVar2 = zzh;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (rte.class) {
                    qof qofVar3 = zzh;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzh = wffVar;
                        qofVar = wffVar;
                    }
                }
                return qofVar;
            case 6:
                return (byte) 1;
            default:
                uod.b();
            case 7:
                return null;
        }
    }
}
