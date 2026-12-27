// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ucg extends hzg {
    private static final ucg zzf;
    private static volatile x7h zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        ucg ucgVar = new ucg();
        zzf = ucgVar;
        hzg.g(ucg.class, ucgVar);
    }

    public static tcg k() {
        return (tcg) ((dzg) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new ucg();
            case 2:
                return new tcg(zzf);
            case 3:
                return new m8h(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x7h x7hVar2 = zzg;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (ucg.class) {
                    x7h x7hVar3 = zzg;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzg = czgVar;
                        x7hVar = czgVar;
                    }
                }
                return x7hVar;
            case 6:
                return (byte) 1;
            default:
                yaf.a();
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
