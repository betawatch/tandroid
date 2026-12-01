// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class obe extends xxe {
    private static final obe zzl;
    private static volatile m6f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        obe obeVar = new obe();
        zzl = obeVar;
        xxe.g(obe.class, obeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new obe();
            case 2:
                return new jbe(zzl);
            case 3:
                return new b7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", lde.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                m6f m6fVar2 = zzm;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (obe.class) {
                    m6f m6fVar3 = zzm;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzm = sxeVar;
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
