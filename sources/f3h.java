// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f3h extends oph {
    private static final f3h zzg;
    private static volatile eyh zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        f3h f3hVar = new f3h();
        zzg = f3hVar;
        oph.g(f3h.class, f3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new f3h();
            case 2:
                return new d3h(zzg);
            case 3:
                return new tyh(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", f5h.h, "zze", f5h.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                eyh eyhVar2 = zzh;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (f3h.class) {
                    eyh eyhVar3 = zzh;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzh = jphVar;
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
