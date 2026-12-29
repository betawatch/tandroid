// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a7h extends ith {
    private static final a7h zzd;
    private static volatile x1i zze;
    private fvh zzc = p2i.d;

    static {
        a7h a7hVar = new a7h();
        zzd = a7hVar;
        ith.g(a7h.class, a7hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new a7h();
            case 2:
                return new x6h(zzd);
            case 3:
                return new n2i(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", s7h.class});
            case 4:
                return zzd;
            case 5:
                x1i x1iVar2 = zze;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (a7h.class) {
                    x1i x1iVar3 = zze;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zze = dthVar;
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
