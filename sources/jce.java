// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jce extends uye {
    private static final jce zzg;
    private static volatile k7f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        jce jceVar = new jce();
        zzg = jceVar;
        uye.g(jce.class, jceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new jce();
            case 2:
                return new hce(zzg);
            case 3:
                return new z7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", jee.h, "zze", jee.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                k7f k7fVar2 = zzh;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (jce.class) {
                    k7f k7fVar3 = zzh;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzh = pyeVar;
                        k7fVar = pyeVar;
                    }
                }
                return k7fVar;
            case 6:
                return (byte) 1;
            default:
                g7d.b();
            case 7:
                return null;
        }
    }
}
