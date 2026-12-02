// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class lbe extends xxe {
    private static final lbe zzg;
    private static volatile m6f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        lbe lbeVar = new lbe();
        zzg = lbeVar;
        xxe.g(lbe.class, lbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new lbe();
            case 2:
                return new jbe(zzg);
            case 3:
                return new b7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", lde.h, "zze", lde.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                m6f m6fVar2 = zzh;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (lbe.class) {
                    m6f m6fVar3 = zzh;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzh = sxeVar;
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
