// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class afe extends j1f {
    private static final afe zzl;
    private static volatile z9f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        afe afeVar = new afe();
        zzl = afeVar;
        j1f.g(afe.class, afeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new afe();
            case 2:
                return new vee(zzl);
            case 3:
                return new oaf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", xge.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                z9f z9fVar2 = zzm;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (afe.class) {
                    z9f z9fVar3 = zzm;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzm = e1fVar;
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
