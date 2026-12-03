// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fde extends uye {
    private static final fde zzi;
    private static volatile k7f zzj;
    private int zzc;
    private mce zzd;
    private ade zze;
    private wce zzf;
    private int zzg;
    private boolean zzh;

    static {
        fde fdeVar = new fde();
        zzi = fdeVar;
        uye.g(fde.class, fdeVar);
    }

    public static ede k() {
        return (ede) ((qye) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new fde();
            case 2:
                return new ede(zzi);
            case 3:
                return new z7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                k7f k7fVar2 = zzj;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (fde.class) {
                    k7f k7fVar3 = zzj;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzj = pyeVar;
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

    public final void j(wce wceVar) {
        this.zzf = wceVar;
        this.zzc |= 4;
    }
}
