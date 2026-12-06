// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hee extends p0f {
    private static final hee zzl;
    private static volatile f9f zzm;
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
        hee heeVar = new hee();
        zzl = heeVar;
        p0f.g(hee.class, heeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new hee();
            case 2:
                return new cee(zzl);
            case 3:
                return new u9f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", ege.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                f9f f9fVar2 = zzm;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (hee.class) {
                    f9f f9fVar3 = zzm;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzm = k0fVar;
                        f9fVar = k0fVar;
                    }
                }
                return f9fVar;
            case 6:
                return (byte) 1;
            default:
                i8d.b();
            case 7:
                return null;
        }
    }
}
