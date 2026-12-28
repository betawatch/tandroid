// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q3h extends oph {
    private static final q3h zzj;
    private static volatile eyh zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        q3h q3hVar = new q3h();
        zzj = q3hVar;
        oph.g(q3h.class, q3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new q3h();
            case 2:
                return new d3h(zzj);
            case 3:
                return new tyh(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                eyh eyhVar2 = zzk;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (q3h.class) {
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
