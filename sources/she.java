// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class she extends h3f {
    private static final she zzi;
    private static volatile xbf zzj;
    private int zzc;
    private zge zzd;
    private nhe zze;
    private jhe zzf;
    private int zzg;
    private boolean zzh;

    static {
        she sheVar = new she();
        zzi = sheVar;
        h3f.g(she.class, sheVar);
    }

    public static rhe k() {
        return (rhe) ((d3f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new she();
            case 2:
                return new rhe(zzi);
            case 3:
                return new mcf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                xbf xbfVar2 = zzj;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (she.class) {
                    xbf xbfVar3 = zzj;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzj = c3fVar;
                        xbfVar = c3fVar;
                    }
                }
                return xbfVar;
            case 6:
                return (byte) 1;
            default:
                bbd.b();
            case 7:
                return null;
        }
    }

    public final void j(jhe jheVar) {
        this.zzf = jheVar;
        this.zzc |= 4;
    }
}
