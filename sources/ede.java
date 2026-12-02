// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ede extends vye {
    private static final ede zzh;
    private static volatile l7f zzi;
    private int zzc;
    private lce zzd;
    private int zze;
    private vce zzf;
    private kce zzg;

    static {
        ede edeVar = new ede();
        zzh = edeVar;
        vye.g(ede.class, edeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new ede();
            case 2:
                return new ice(zzh);
            case 3:
                return new a8f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                l7f l7fVar2 = zzi;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (ede.class) {
                    l7f l7fVar3 = zzi;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzi = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }
}
