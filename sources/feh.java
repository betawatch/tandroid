// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class feh extends p0i {
    private static final x1i zzd = new oqf((byte) 3);
    private static final feh zze;
    private static volatile g9i zzf;
    private c2i zzc = p0i.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [oqf, x1i] */
    static {
        feh fehVar = new feh();
        zze = fehVar;
        p0i.g(feh.class, fehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new feh();
            case 2:
                return new eeh(zze);
            case 3:
                return new v9i(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", ggh.h});
            case 4:
                return zze;
            case 5:
                g9i g9iVar2 = zzf;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (feh.class) {
                    g9i g9iVar3 = zzf;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzf = k0iVar;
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
