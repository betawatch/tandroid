// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oeh extends w0i {
    private static final oeh zzd;
    private static volatile m9i zze;
    private u2i zzc = dai.d;

    static {
        oeh oehVar = new oeh();
        zzd = oehVar;
        w0i.g(oeh.class, oehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new oeh();
            case 2:
                return new leh(zzd);
            case 3:
                return new bai(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", gfh.class});
            case 4:
                return zzd;
            case 5:
                m9i m9iVar2 = zze;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (oeh.class) {
                    m9i m9iVar3 = zze;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zze = r0iVar;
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
