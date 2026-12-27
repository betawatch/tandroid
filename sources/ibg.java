// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ibg extends sxg {
    private static final ibg zzg;
    private static volatile i6h zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        ibg ibgVar = new ibg();
        zzg = ibgVar;
        sxg.g(ibg.class, ibgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new ibg();
            case 2:
                return new gbg(zzg);
            case 3:
                return new x6h(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", idg.h, "zze", idg.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                i6h i6hVar2 = zzh;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (ibg.class) {
                    i6h i6hVar3 = zzh;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzh = nxgVar;
                        i6hVar = nxgVar;
                    }
                }
                return i6hVar;
            case 6:
                return (byte) 1;
            default:
                j9f.a();
            case 7:
                return null;
        }
    }
}
