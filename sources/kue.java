// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kue extends bgf {
    private static final kue zzf;
    private static volatile qof zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        kue kueVar = new kue();
        zzf = kueVar;
        bgf.g(kue.class, kueVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new kue();
            case 2:
                return new pte(zzf);
            case 3:
                return new fpf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                qof qofVar2 = zzg;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (kue.class) {
                    qof qofVar3 = zzg;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzg = wffVar;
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
