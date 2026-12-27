// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sbg extends sxg {
    private static final sbg zzj;
    private static volatile i6h zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        sbg sbgVar = new sbg();
        zzj = sbgVar;
        sxg.g(sbg.class, sbgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new sbg();
            case 2:
                return new gbg(zzj);
            case 3:
                return new x6h(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", idg.f, "zze", idg.e, "zzf", idg.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                i6h i6hVar2 = zzk;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (sbg.class) {
                    i6h i6hVar3 = zzk;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzk = nxgVar;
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
