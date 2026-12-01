// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ibe extends xxe {
    private static final ibe zzf;
    private static volatile m6f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        ibe ibeVar = new ibe();
        zzf = ibeVar;
        xxe.g(ibe.class, ibeVar);
    }

    public static hbe k() {
        return (hbe) ((txe) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new ibe();
            case 2:
                return new hbe(zzf);
            case 3:
                return new b7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                m6f m6fVar2 = zzg;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (ibe.class) {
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
