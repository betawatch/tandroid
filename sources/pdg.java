// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pdg extends hzg {
    private static final pdg zzf;
    private static volatile x7h zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        pdg pdgVar = new pdg();
        zzf = pdgVar;
        hzg.g(pdg.class, pdgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new pdg();
            case 2:
                return new vcg(zzf);
            case 3:
                return new m8h(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x7h x7hVar2 = zzg;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (pdg.class) {
                    x7h x7hVar3 = zzg;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzg = czgVar;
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
