// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kce extends vye {
    private static final kce zzg;
    private static volatile l7f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        kce kceVar = new kce();
        zzg = kceVar;
        vye.g(kce.class, kceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new kce();
            case 2:
                return new ice(zzg);
            case 3:
                return new a8f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", kee.h, "zze", kee.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                l7f l7fVar2 = zzh;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (kce.class) {
                    l7f l7fVar3 = zzh;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzh = qyeVar;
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
