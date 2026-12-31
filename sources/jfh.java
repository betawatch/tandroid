// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jfh extends w0i {
    private static final jfh zzi;
    private static volatile m9i zzj;
    private int zzc;
    private qeh zzd;
    private efh zze;
    private afh zzf;
    private int zzg;
    private boolean zzh;

    static {
        jfh jfhVar = new jfh();
        zzi = jfhVar;
        w0i.g(jfh.class, jfhVar);
    }

    public static ifh k() {
        return (ifh) ((s0i) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new jfh();
            case 2:
                return new ifh(zzi);
            case 3:
                return new bai(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                m9i m9iVar2 = zzj;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (jfh.class) {
                    m9i m9iVar3 = zzj;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzj = r0iVar;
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

    public final void j(afh afhVar) {
        this.zzf = afhVar;
        this.zzc |= 4;
    }
}
