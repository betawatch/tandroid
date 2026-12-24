// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cke extends p6f {
    private static final cke zzf;
    private static volatile fff zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        cke ckeVar = new cke();
        zzf = ckeVar;
        p6f.g(cke.class, ckeVar);
    }

    public static bke k() {
        return (bke) ((l6f) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new cke();
            case 2:
                return new bke(zzf);
            case 3:
                return new uff(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                fff fffVar2 = zzg;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (cke.class) {
                    fff fffVar3 = zzg;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzg = k6fVar;
                        fffVar = k6fVar;
                    }
                }
                return fffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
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
