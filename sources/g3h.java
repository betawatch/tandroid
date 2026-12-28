// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g3h extends oph {
    private static final g3h zzd;
    private static volatile eyh zze;
    private mrh zzc = wyh.d;

    static {
        g3h g3hVar = new g3h();
        zzd = g3hVar;
        oph.g(g3h.class, g3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new g3h();
            case 2:
                return new d3h(zzd);
            case 3:
                return new tyh(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", y3h.class});
            case 4:
                return zzd;
            case 5:
                eyh eyhVar2 = zze;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (g3h.class) {
                    eyh eyhVar3 = zze;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zze = jphVar;
                        eyhVar = jphVar;
                    }
                }
                return eyhVar;
            case 6:
                return (byte) 1;
            default:
                i1g.a();
            case 7:
                return null;
        }
    }
}
