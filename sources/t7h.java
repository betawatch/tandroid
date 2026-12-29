// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t7h extends ith {
    private static final t7h zzh;
    private static volatile x1i zzi;
    private int zzc;
    private a7h zzd;
    private int zze;
    private k7h zzf;
    private z6h zzg;

    static {
        t7h t7hVar = new t7h();
        zzh = t7hVar;
        ith.g(t7h.class, t7hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new t7h();
            case 2:
                return new x6h(zzh);
            case 3:
                return new n2i(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                x1i x1iVar2 = zzi;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (t7h.class) {
                    x1i x1iVar3 = zzi;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zzi = dthVar;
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
