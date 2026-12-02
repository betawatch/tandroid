// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gde extends vye {
    private static final gde zzi;
    private static volatile l7f zzj;
    private int zzc;
    private nce zzd;
    private bde zze;
    private xce zzf;
    private int zzg;
    private boolean zzh;

    static {
        gde gdeVar = new gde();
        zzi = gdeVar;
        vye.g(gde.class, gdeVar);
    }

    public static fde k() {
        return (fde) ((rye) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new gde();
            case 2:
                return new fde(zzi);
            case 3:
                return new a8f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                l7f l7fVar2 = zzj;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (gde.class) {
                    l7f l7fVar3 = zzj;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzj = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }

    public final void j(xce xceVar) {
        this.zzf = xceVar;
        this.zzc |= 4;
    }
}
