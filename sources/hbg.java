// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hbg extends sxg {
    private static final azg zzd = new mme((byte) 3);
    private static final hbg zze;
    private static volatile i6h zzf;
    private fzg zzc = sxg.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [azg, mme] */
    static {
        hbg hbgVar = new hbg();
        zze = hbgVar;
        sxg.g(hbg.class, hbgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new hbg();
            case 2:
                return new gbg(zze);
            case 3:
                return new x6h(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", idg.h});
            case 4:
                return zze;
            case 5:
                i6h i6hVar2 = zzf;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (hbg.class) {
                    i6h i6hVar3 = zzf;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzf = nxgVar;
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
