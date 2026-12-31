// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class keh extends w0i {
    private static final keh zzf;
    private static volatile m9i zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        keh kehVar = new keh();
        zzf = kehVar;
        w0i.g(keh.class, kehVar);
    }

    public static jeh k() {
        return (jeh) ((s0i) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new keh();
            case 2:
                return new jeh(zzf);
            case 3:
                return new bai(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                m9i m9iVar2 = zzg;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (keh.class) {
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
