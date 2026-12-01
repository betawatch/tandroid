// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class mbe extends xxe {
    private static final mbe zzd;
    private static volatile m6f zze;
    private uze zzc = d7f.d;

    static {
        mbe mbeVar = new mbe();
        zzd = mbeVar;
        xxe.g(mbe.class, mbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new mbe();
            case 2:
                return new jbe(zzd);
            case 3:
                return new b7f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", ece.class});
            case 4:
                return zzd;
            case 5:
                m6f m6fVar2 = zze;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (mbe.class) {
                    m6f m6fVar3 = zze;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zze = sxeVar;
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
