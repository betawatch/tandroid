// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eee extends p0f {
    private static final eee zzg;
    private static volatile f9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        eee eeeVar = new eee();
        zzg = eeeVar;
        p0f.g(eee.class, eeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new eee();
            case 2:
                return new cee(zzg);
            case 3:
                return new u9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", ege.h, "zze", ege.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                f9f f9fVar2 = zzh;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (eee.class) {
                    f9f f9fVar3 = zzh;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzh = k0fVar;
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
