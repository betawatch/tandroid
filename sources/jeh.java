// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jeh extends p0i {
    private static final jeh zzl;
    private static volatile g9i zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        jeh jehVar = new jeh();
        zzl = jehVar;
        p0i.g(jeh.class, jehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new jeh();
            case 2:
                return new eeh(zzl);
            case 3:
                return new v9i(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", ggh.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                g9i g9iVar2 = zzm;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (jeh.class) {
                    g9i g9iVar3 = zzm;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzm = k0iVar;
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
