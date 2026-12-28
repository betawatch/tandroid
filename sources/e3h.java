// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e3h extends oph {
    private static final wqh zzd = new pef((byte) 3);
    private static final e3h zze;
    private static volatile eyh zzf;
    private brh zzc = oph.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [pef, wqh] */
    static {
        e3h e3hVar = new e3h();
        zze = e3hVar;
        oph.g(e3h.class, e3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new e3h();
            case 2:
                return new d3h(zze);
            case 3:
                return new tyh(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", f5h.h});
            case 4:
                return zze;
            case 5:
                eyh eyhVar2 = zzf;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (e3h.class) {
                    eyh eyhVar3 = zzf;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzf = jphVar;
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
