// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bde extends uye {
    private static final bde zzf;
    private static volatile k7f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        bde bdeVar = new bde();
        zzf = bdeVar;
        uye.g(bde.class, bdeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new bde();
            case 2:
                return new hce(zzf);
            case 3:
                return new z7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                k7f k7fVar2 = zzg;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (bde.class) {
                    k7f k7fVar3 = zzg;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzg = pyeVar;
                        k7fVar = pyeVar;
                    }
                }
                return k7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }
}
