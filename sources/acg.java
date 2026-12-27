// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class acg extends sxg {
    private static final acg zzf;
    private static volatile i6h zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        acg acgVar = new acg();
        zzf = acgVar;
        sxg.g(acg.class, acgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new acg();
            case 2:
                return new gbg(zzf);
            case 3:
                return new x6h(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                i6h i6hVar2 = zzg;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (acg.class) {
                    i6h i6hVar3 = zzg;
                    i6hVar = i6hVar3;
                    if (i6hVar3 == null) {
                        ?? nxgVar = new nxg();
                        zzg = nxgVar;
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
