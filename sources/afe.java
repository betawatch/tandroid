// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class afe extends p0f {
    private static final afe zzi;
    private static volatile f9f zzj;
    private int zzc;
    private hee zzd;
    private vee zze;
    private ree zzf;
    private int zzg;
    private boolean zzh;

    static {
        afe afeVar = new afe();
        zzi = afeVar;
        p0f.g(afe.class, afeVar);
    }

    public static zee k() {
        return (zee) ((l0f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new afe();
            case 2:
                return new zee(zzi);
            case 3:
                return new u9f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                f9f f9fVar2 = zzj;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (afe.class) {
                    f9f f9fVar3 = zzj;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzj = k0fVar;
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

    public final void j(ree reeVar) {
        this.zzf = reeVar;
        this.zzc |= 4;
    }
}
