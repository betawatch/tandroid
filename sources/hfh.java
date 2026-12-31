// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hfh extends w0i {
    private static final hfh zzh;
    private static volatile m9i zzi;
    private int zzc;
    private oeh zzd;
    private int zze;
    private yeh zzf;
    private neh zzg;

    static {
        hfh hfhVar = new hfh();
        zzh = hfhVar;
        w0i.g(hfh.class, hfhVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new hfh();
            case 2:
                return new leh(zzh);
            case 3:
                return new bai(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                m9i m9iVar2 = zzi;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (hfh.class) {
                    m9i m9iVar3 = zzi;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzi = r0iVar;
                        m9iVar = r0iVar;
                    }
                }
                return m9iVar;
            case 6:
                return (byte) 1;
            default:
                scg.a();
            case 7:
                return null;
        }
    }
}
