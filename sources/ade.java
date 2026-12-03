// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ade extends uye {
    private static final ade zzj;
    private static volatile k7f zzk;
    private int zzc;
    private long zze;
    private gce zzf;
    private tce zzh;
    private ice zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        ade adeVar = new ade();
        zzj = adeVar;
        uye.g(ade.class, adeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new ade();
            case 2:
                return new hce(zzj);
            case 3:
                return new z7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                k7f k7fVar2 = zzk;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (ade.class) {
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
