// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bee extends p0f {
    private static final bee zzf;
    private static volatile f9f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        bee beeVar = new bee();
        zzf = beeVar;
        p0f.g(bee.class, beeVar);
    }

    public static aee k() {
        return (aee) ((l0f) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new bee();
            case 2:
                return new aee(zzf);
            case 3:
                return new u9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                f9f f9fVar2 = zzg;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (bee.class) {
                    f9f f9fVar3 = zzg;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzg = k0fVar;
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
