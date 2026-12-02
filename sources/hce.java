// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hce extends xxe {
    private static final hce zzi;
    private static volatile m6f zzj;
    private int zzc;
    private obe zzd;
    private cce zze;
    private ybe zzf;
    private int zzg;
    private boolean zzh;

    static {
        hce hceVar = new hce();
        zzi = hceVar;
        xxe.g(hce.class, hceVar);
    }

    public static gce k() {
        return (gce) ((txe) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new hce();
            case 2:
                return new gce(zzi);
            case 3:
                return new b7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                m6f m6fVar2 = zzj;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (hce.class) {
                    m6f m6fVar3 = zzj;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzj = sxeVar;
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

    public final void j(ybe ybeVar) {
        this.zzf = ybeVar;
        this.zzc |= 4;
    }
}
