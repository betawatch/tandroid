// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b4h extends oph {
    private static final b4h zzi;
    private static volatile eyh zzj;
    private int zzc;
    private i3h zzd;
    private w3h zze;
    private s3h zzf;
    private int zzg;
    private boolean zzh;

    static {
        b4h b4hVar = new b4h();
        zzi = b4hVar;
        oph.g(b4h.class, b4hVar);
    }

    public static a4h k() {
        return (a4h) ((kph) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new b4h();
            case 2:
                return new a4h(zzi);
            case 3:
                return new tyh(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                eyh eyhVar2 = zzj;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (b4h.class) {
                    eyh eyhVar3 = zzj;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzj = jphVar;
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

    public final void j(s3h s3hVar) {
        this.zzf = s3hVar;
        this.zzc |= 4;
    }
}
