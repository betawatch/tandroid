// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bde extends vye {
    private static final bde zzj;
    private static volatile l7f zzk;
    private int zzc;
    private long zze;
    private hce zzf;
    private uce zzh;
    private jce zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        bde bdeVar = new bde();
        zzj = bdeVar;
        vye.g(bde.class, bdeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new bde();
            case 2:
                return new ice(zzj);
            case 3:
                return new a8f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l7f l7fVar2 = zzk;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (bde.class) {
                    l7f l7fVar3 = zzk;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzk = qyeVar;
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
