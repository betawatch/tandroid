// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rfe extends j1f {
    private static final rfe zzh;
    private static volatile z9f zzi;
    private int zzc;
    private yee zzd;
    private int zze;
    private ife zzf;
    private xee zzg;

    static {
        rfe rfeVar = new rfe();
        zzh = rfeVar;
        j1f.g(rfe.class, rfeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new rfe();
            case 2:
                return new vee(zzh);
            case 3:
                return new oaf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                z9f z9fVar2 = zzi;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (rfe.class) {
                    z9f z9fVar3 = zzi;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzi = e1fVar;
                        z9fVar = e1fVar;
                    }
                }
                return z9fVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
            case 7:
                return null;
        }
    }
}
