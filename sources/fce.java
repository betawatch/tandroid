// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class fce extends xxe {
    private static final fce zzh;
    private static volatile m6f zzi;
    private int zzc;
    private mbe zzd;
    private int zze;
    private wbe zzf;
    private lbe zzg;

    static {
        fce fceVar = new fce();
        zzh = fceVar;
        xxe.g(fce.class, fceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new fce();
            case 2:
                return new jbe(zzh);
            case 3:
                return new b7f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                m6f m6fVar2 = zzi;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (fce.class) {
                    m6f m6fVar3 = zzi;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzi = sxeVar;
                        m6fVar = sxeVar;
                    }
                }
                return m6fVar;
            case 6:
                return (byte) 1;
            default:
                u5d.b();
            case 7:
                return null;
        }
    }
}
