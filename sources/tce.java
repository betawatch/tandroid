// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tce extends uye {
    private static final tce zzj;
    private static volatile k7f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        tce tceVar = new tce();
        zzj = tceVar;
        uye.g(tce.class, tceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new tce();
            case 2:
                return new hce(zzj);
            case 3:
                return new z7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", jee.f, "zze", jee.e, "zzf", jee.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                k7f k7fVar2 = zzk;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (tce.class) {
                    k7f k7fVar3 = zzk;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzk = pyeVar;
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
