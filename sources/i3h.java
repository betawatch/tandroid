// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i3h extends oph {
    private static final i3h zzl;
    private static volatile eyh zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        i3h i3hVar = new i3h();
        zzl = i3hVar;
        oph.g(i3h.class, i3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new i3h();
            case 2:
                return new d3h(zzl);
            case 3:
                return new tyh(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", f5h.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                eyh eyhVar2 = zzm;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (i3h.class) {
                    eyh eyhVar3 = zzm;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzm = jphVar;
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
