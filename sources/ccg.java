// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ccg extends sxg {
    private static final ccg zzh;
    private static volatile i6h zzi;
    private int zzc;
    private jbg zzd;
    private int zze;
    private tbg zzf;
    private ibg zzg;

    static {
        ccg ccgVar = new ccg();
        zzh = ccgVar;
        sxg.g(ccg.class, ccgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new ccg();
            case 2:
                return new gbg(zzh);
            case 3:
                return new x6h(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                i6h i6hVar2 = zzi;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (ccg.class) {
                    i6h i6hVar3 = zzi;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzi = nxgVar;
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
