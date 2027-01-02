// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qeh extends p0i {
    private static final qeh zzj;
    private static volatile g9i zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        qeh qehVar = new qeh();
        zzj = qehVar;
        p0i.g(qeh.class, qehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new qeh();
            case 2:
                return new eeh(zzj);
            case 3:
                return new v9i(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", ggh.f, "zze", ggh.e, "zzf", ggh.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                g9i g9iVar2 = zzk;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (qeh.class) {
                    g9i g9iVar3 = zzk;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzk = k0iVar;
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
