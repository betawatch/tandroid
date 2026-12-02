// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class kbe extends xxe {
    private static final eze zzd = new lfd((byte) 2);
    private static final kbe zze;
    private static volatile m6f zzf;
    private jze zzc = xxe.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [eze, lfd] */
    static {
        kbe kbeVar = new kbe();
        zze = kbeVar;
        xxe.g(kbe.class, kbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new kbe();
            case 2:
                return new jbe(zze);
            case 3:
                return new b7f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", lde.h});
            case 4:
                return zze;
            case 5:
                m6f m6fVar2 = zzf;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (kbe.class) {
                    m6f m6fVar3 = zzf;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzf = sxeVar;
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
