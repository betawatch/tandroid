// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class l8e extends bve {
    private static final l8e zzf;
    private static volatile r3f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        l8e l8eVar = new l8e();
        zzf = l8eVar;
        bve.g(l8e.class, l8eVar);
    }

    public static k8e k() {
        return (k8e) ((xue) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new l8e();
            case 2:
                return new k8e(zzf);
            case 3:
                return new g4f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                r3f r3fVar2 = zzg;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (l8e.class) {
                    r3f r3fVar3 = zzg;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzg = wueVar;
                        r3fVar = wueVar;
                    }
                }
                return r3fVar;
            case 6:
                return (byte) 1;
            default:
                m6d.a();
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
