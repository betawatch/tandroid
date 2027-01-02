// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class deh extends p0i {
    private static final deh zzf;
    private static volatile g9i zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        deh dehVar = new deh();
        zzf = dehVar;
        p0i.g(deh.class, dehVar);
    }

    public static ceh k() {
        return (ceh) ((l0i) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new deh();
            case 2:
                return new ceh(zzf);
            case 3:
                return new v9i(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                g9i g9iVar2 = zzg;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (deh.class) {
                    g9i g9iVar3 = zzg;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzg = k0iVar;
                        g9iVar = k0iVar;
                    }
                }
                return g9iVar;
            case 6:
                return (byte) 1;
            default:
                tag.b();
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
