// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nce extends vye {
    private static final nce zzl;
    private static volatile l7f zzm;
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
        nce nceVar = new nce();
        zzl = nceVar;
        vye.g(nce.class, nceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new nce();
            case 2:
                return new ice(zzl);
            case 3:
                return new a8f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", kee.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                l7f l7fVar2 = zzm;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (nce.class) {
                    l7f l7fVar3 = zzm;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzm = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }
}
