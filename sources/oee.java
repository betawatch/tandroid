// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oee extends p0f {
    private static final oee zzj;
    private static volatile f9f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        oee oeeVar = new oee();
        zzj = oeeVar;
        p0f.g(oee.class, oeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new oee();
            case 2:
                return new cee(zzj);
            case 3:
                return new u9f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", ege.f, "zze", ege.e, "zzf", ege.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                f9f f9fVar2 = zzk;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (oee.class) {
                    f9f f9fVar3 = zzk;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzk = k0fVar;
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
