// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fae extends uwe {
    private static final fae zzf;
    private static volatile j5f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        fae faeVar = new fae();
        zzf = faeVar;
        uwe.g(fae.class, faeVar);
    }

    public static eae k() {
        return (eae) ((qwe) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new fae();
            case 2:
                return new eae(zzf);
            case 3:
                return new y5f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                j5f j5fVar2 = zzg;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (fae.class) {
                    j5f j5fVar3 = zzg;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzg = pweVar;
                        j5fVar = pweVar;
                    }
                }
                return j5fVar;
            case 6:
                return (byte) 1;
            default:
                p4d.b();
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
