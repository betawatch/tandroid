// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class dde extends uye {
    private static final dde zzh;
    private static volatile k7f zzi;
    private int zzc;
    private kce zzd;
    private int zze;
    private uce zzf;
    private jce zzg;

    static {
        dde ddeVar = new dde();
        zzh = ddeVar;
        uye.g(dde.class, ddeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new dde();
            case 2:
                return new hce(zzh);
            case 3:
                return new z7f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                k7f k7fVar2 = zzi;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (dde.class) {
                    k7f k7fVar3 = zzi;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzi = pyeVar;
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
