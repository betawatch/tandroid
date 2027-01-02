// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cfh extends p0i {
    private static final cfh zzi;
    private static volatile g9i zzj;
    private int zzc;
    private jeh zzd;
    private xeh zze;
    private teh zzf;
    private int zzg;
    private boolean zzh;

    static {
        cfh cfhVar = new cfh();
        zzi = cfhVar;
        p0i.g(cfh.class, cfhVar);
    }

    public static bfh k() {
        return (bfh) ((l0i) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new cfh();
            case 2:
                return new bfh(zzi);
            case 3:
                return new v9i(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                g9i g9iVar2 = zzj;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (cfh.class) {
                    g9i g9iVar3 = zzj;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzj = k0iVar;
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

    public final void j(teh tehVar) {
        this.zzf = tehVar;
        this.zzc |= 4;
    }
}
