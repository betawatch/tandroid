// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lue extends bgf {
    private static final lue zzh;
    private static volatile qof zzi;
    private int zzc;
    private ste zzd;
    private int zze;
    private cue zzf;
    private rte zzg;

    static {
        lue lueVar = new lue();
        zzh = lueVar;
        bgf.g(lue.class, lueVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new lue();
            case 2:
                return new pte(zzh);
            case 3:
                return new fpf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                qof qofVar2 = zzi;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (lue.class) {
                    qof qofVar3 = zzi;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzi = wffVar;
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
