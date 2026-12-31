// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class neh extends w0i {
    private static final neh zzg;
    private static volatile m9i zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        neh nehVar = new neh();
        zzg = nehVar;
        w0i.g(neh.class, nehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new neh();
            case 2:
                return new leh(zzg);
            case 3:
                return new bai(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", ngh.h, "zze", ngh.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                m9i m9iVar2 = zzh;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (neh.class) {
                    m9i m9iVar3 = zzh;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzh = r0iVar;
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
