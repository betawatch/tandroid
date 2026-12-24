// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qte extends bgf {
    private static final jhf zzd = new v4d((byte) 3);
    private static final qte zze;
    private static volatile qof zzf;
    private nhf zzc = bgf.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [jhf, v4d] */
    static {
        qte qteVar = new qte();
        zze = qteVar;
        bgf.g(qte.class, qteVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new qte();
            case 2:
                return new pte(zze);
            case 3:
                return new fpf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", rve.h});
            case 4:
                return zze;
            case 5:
                qof qofVar2 = zzf;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (qte.class) {
                    qof qofVar3 = zzf;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzf = wffVar;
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
