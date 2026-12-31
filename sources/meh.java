// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class meh extends w0i {
    private static final e2i zzd = new pqf((byte) 3);
    private static final meh zze;
    private static volatile m9i zzf;
    private j2i zzc = w0i.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [e2i, pqf] */
    static {
        meh mehVar = new meh();
        zze = mehVar;
        w0i.g(meh.class, mehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new meh();
            case 2:
                return new leh(zze);
            case 3:
                return new bai(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", ngh.h});
            case 4:
                return zze;
            case 5:
                m9i m9iVar2 = zzf;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (meh.class) {
                    m9i m9iVar3 = zzf;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzf = r0iVar;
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
