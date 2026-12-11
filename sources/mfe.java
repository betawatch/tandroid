// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mfe extends a1f {
    private static final mfe zzi;
    private static volatile q9f zzj;
    private int zzc;
    private tee zzd;
    private hfe zze;
    private dfe zzf;
    private int zzg;
    private boolean zzh;

    static {
        mfe mfeVar = new mfe();
        zzi = mfeVar;
        a1f.g(mfe.class, mfeVar);
    }

    public static lfe k() {
        return (lfe) ((w0f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new mfe();
            case 2:
                return new lfe(zzi);
            case 3:
                return new faf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                q9f q9fVar2 = zzj;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (mfe.class) {
                    q9f q9fVar3 = zzj;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzj = v0fVar;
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

    public final void j(dfe dfeVar) {
        this.zzf = dfeVar;
        this.zzc |= 4;
    }
}
