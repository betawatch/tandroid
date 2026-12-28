// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c3h extends oph {
    private static final c3h zzf;
    private static volatile eyh zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        c3h c3hVar = new c3h();
        zzf = c3hVar;
        oph.g(c3h.class, c3hVar);
    }

    public static b3h k() {
        return (b3h) ((kph) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new c3h();
            case 2:
                return new b3h(zzf);
            case 3:
                return new tyh(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                eyh eyhVar2 = zzg;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (c3h.class) {
                    eyh eyhVar3 = zzg;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzg = jphVar;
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
