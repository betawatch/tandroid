// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class heh extends p0i {
    private static final heh zzd;
    private static volatile g9i zze;
    private n2i zzc = x9i.d;

    static {
        heh hehVar = new heh();
        zzd = hehVar;
        p0i.g(heh.class, hehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new heh();
            case 2:
                return new eeh(zzd);
            case 3:
                return new v9i(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zeh.class});
            case 4:
                return zzd;
            case 5:
                g9i g9iVar2 = zze;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (heh.class) {
                    g9i g9iVar3 = zze;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zze = k0iVar;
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
