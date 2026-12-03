// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gce extends uye {
    private static final gce zzf;
    private static volatile k7f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        gce gceVar = new gce();
        zzf = gceVar;
        uye.g(gce.class, gceVar);
    }

    public static fce k() {
        return (fce) ((qye) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new gce();
            case 2:
                return new fce(zzf);
            case 3:
                return new z7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                k7f k7fVar2 = zzg;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (gce.class) {
                    k7f k7fVar3 = zzg;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzg = pyeVar;
                        k7fVar = pyeVar;
                    }
                }
                return k7fVar;
            case 6:
                return (byte) 1;
            default:
                g7d.b();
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
