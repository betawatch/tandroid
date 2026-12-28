// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p3h extends oph {
    private static final p3h zzj;
    private static volatile eyh zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        p3h p3hVar = new p3h();
        zzj = p3hVar;
        oph.g(p3h.class, p3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new p3h();
            case 2:
                return new d3h(zzj);
            case 3:
                return new tyh(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", f5h.f, "zze", f5h.e, "zzf", f5h.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                eyh eyhVar2 = zzk;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (p3h.class) {
                    eyh eyhVar3 = zzk;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzk = jphVar;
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
