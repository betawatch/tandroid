// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class geh extends p0i {
    private static final geh zzg;
    private static volatile g9i zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        geh gehVar = new geh();
        zzg = gehVar;
        p0i.g(geh.class, gehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new geh();
            case 2:
                return new eeh(zzg);
            case 3:
                return new v9i(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", ggh.h, "zze", ggh.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                g9i g9iVar2 = zzh;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (geh.class) {
                    g9i g9iVar3 = zzh;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzh = k0iVar;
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
}
