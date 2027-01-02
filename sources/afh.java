// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class afh extends p0i {
    private static final afh zzh;
    private static volatile g9i zzi;
    private int zzc;
    private heh zzd;
    private int zze;
    private reh zzf;
    private geh zzg;

    static {
        afh afhVar = new afh();
        zzh = afhVar;
        p0i.g(afh.class, afhVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new afh();
            case 2:
                return new eeh(zzh);
            case 3:
                return new v9i(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                g9i g9iVar2 = zzi;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (afh.class) {
                    g9i g9iVar3 = zzi;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzi = k0iVar;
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
