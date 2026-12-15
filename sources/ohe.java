// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ohe extends h3f {
    private static final ohe zzf;
    private static volatile xbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ohe oheVar = new ohe();
        zzf = oheVar;
        h3f.g(ohe.class, oheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new ohe();
            case 2:
                return new uge(zzf);
            case 3:
                return new mcf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                xbf xbfVar2 = zzg;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (ohe.class) {
                    xbf xbfVar3 = zzg;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzg = c3fVar;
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
}
