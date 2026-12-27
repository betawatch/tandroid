// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lbg extends sxg {
    private static final lbg zzl;
    private static volatile i6h zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        lbg lbgVar = new lbg();
        zzl = lbgVar;
        sxg.g(lbg.class, lbgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new lbg();
            case 2:
                return new gbg(zzl);
            case 3:
                return new x6h(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", idg.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                i6h i6hVar2 = zzm;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (lbg.class) {
                    i6h i6hVar3 = zzm;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzm = nxgVar;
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
