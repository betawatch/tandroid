// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class iue extends bgf {
    private static final iue zzj;
    private static volatile qof zzk;
    private int zzc;
    private long zze;
    private ote zzf;
    private bue zzh;
    private qte zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        iue iueVar = new iue();
        zzj = iueVar;
        bgf.g(iue.class, iueVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, qof] */
    @Override // bgf
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new iue();
            case 2:
                return new pte(zzj);
            case 3:
                return new fpf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                qof qofVar2 = zzk;
                if (qofVar2 != null) {
                    return qofVar2;
                }
                synchronized (iue.class) {
                    qof qofVar3 = zzk;
                    qofVar = qofVar3;
                    if (qofVar3 == null) {
                        ?? wffVar = new wff();
                        zzk = wffVar;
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
