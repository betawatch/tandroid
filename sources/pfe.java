// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pfe extends j1f {
    private static final pfe zzf;
    private static volatile z9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        pfe pfeVar = new pfe();
        zzf = pfeVar;
        j1f.g(pfe.class, pfeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new pfe();
            case 2:
                return new vee(zzf);
            case 3:
                return new oaf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                z9f z9fVar2 = zzg;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (pfe.class) {
                    z9f z9fVar3 = zzg;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzg = e1fVar;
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
