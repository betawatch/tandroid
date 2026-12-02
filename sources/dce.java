// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dce extends xxe {
    private static final dce zzf;
    private static volatile m6f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        dce dceVar = new dce();
        zzf = dceVar;
        xxe.g(dce.class, dceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new dce();
            case 2:
                return new jbe(zzf);
            case 3:
                return new b7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                m6f m6fVar2 = zzg;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (dce.class) {
                    m6f m6fVar3 = zzg;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzg = sxeVar;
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
