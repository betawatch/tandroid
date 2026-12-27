// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fbg extends sxg {
    private static final fbg zzf;
    private static volatile i6h zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        fbg fbgVar = new fbg();
        zzf = fbgVar;
        sxg.g(fbg.class, fbgVar);
    }

    public static ebg k() {
        return (ebg) ((oxg) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i6h, java.lang.Object] */
    @Override // sxg
    public final Object d(int i) {
        i6h i6hVar;
        switch (scg.a[i - 1]) {
            case 1:
                return new fbg();
            case 2:
                return new ebg(zzf);
            case 3:
                return new x6h(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                i6h i6hVar2 = zzg;
                if (i6hVar2 != null) {
                    return i6hVar2;
                }
                synchronized (fbg.class) {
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
