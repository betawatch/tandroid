// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ofe extends j1f {
    private static final ofe zzj;
    private static volatile z9f zzk;
    private int zzc;
    private long zze;
    private uee zzf;
    private hfe zzh;
    private wee zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        ofe ofeVar = new ofe();
        zzj = ofeVar;
        j1f.g(ofe.class, ofeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new ofe();
            case 2:
                return new vee(zzj);
            case 3:
                return new oaf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                z9f z9fVar2 = zzk;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (ofe.class) {
                    z9f z9fVar3 = zzk;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzk = e1fVar;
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
