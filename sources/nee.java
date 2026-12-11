// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nee extends a1f {
    private static final nee zzf;
    private static volatile q9f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        nee neeVar = new nee();
        zzf = neeVar;
        a1f.g(nee.class, neeVar);
    }

    public static mee k() {
        return (mee) ((w0f) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new nee();
            case 2:
                return new mee(zzf);
            case 3:
                return new faf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                q9f q9fVar2 = zzg;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (nee.class) {
                    q9f q9fVar3 = zzg;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzg = v0fVar;
                        q9fVar = v0fVar;
                    }
                }
                return q9fVar;
            case 6:
                return (byte) 1;
            default:
                t8d.b();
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
