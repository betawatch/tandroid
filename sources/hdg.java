// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hdg extends hzg {
    private static final hdg zzj;
    private static volatile x7h zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        hdg hdgVar = new hdg();
        zzj = hdgVar;
        hzg.g(hdg.class, hdgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new hdg();
            case 2:
                return new vcg(zzj);
            case 3:
                return new m8h(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", xeg.f, "zze", xeg.e, "zzf", xeg.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                x7h x7hVar2 = zzk;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (hdg.class) {
                    x7h x7hVar3 = zzk;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzk = czgVar;
                        x7hVar = czgVar;
                    }
                }
                return x7hVar;
            case 6:
                return (byte) 1;
            default:
                yaf.a();
            case 7:
                return null;
        }
    }
}
