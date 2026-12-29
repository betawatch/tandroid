// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s7h extends ith {
    private static final s7h zzf;
    private static volatile x1i zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        s7h s7hVar = new s7h();
        zzf = s7hVar;
        ith.g(s7h.class, s7hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new s7h();
            case 2:
                return new x6h(zzf);
            case 3:
                return new n2i(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x1i x1iVar2 = zzg;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (s7h.class) {
                    x1i x1iVar3 = zzg;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zzg = dthVar;
                        x1iVar = dthVar;
                    }
                }
                return x1iVar;
            case 6:
                return (byte) 1;
            default:
                i3g.b();
            case 7:
                return null;
        }
    }
}
