// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ffh extends w0i {
    private static final ffh zzf;
    private static volatile m9i zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ffh ffhVar = new ffh();
        zzf = ffhVar;
        w0i.g(ffh.class, ffhVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new ffh();
            case 2:
                return new leh(zzf);
            case 3:
                return new bai(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                m9i m9iVar2 = zzg;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (ffh.class) {
                    m9i m9iVar3 = zzg;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzg = r0iVar;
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
