// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ete extends sef {
    private static final ete zzi;
    private static volatile hnf zzj;
    private int zzc;
    private lse zzd;
    private zse zze;
    private vse zzf;
    private int zzg;
    private boolean zzh;

    static {
        ete eteVar = new ete();
        zzi = eteVar;
        sef.g(ete.class, eteVar);
    }

    public static dte k() {
        return (dte) ((oef) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [hnf, java.lang.Object] */
    @Override // sef
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new ete();
            case 2:
                return new dte(zzi);
            case 3:
                return new wnf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                hnf hnfVar2 = zzj;
                if (hnfVar2 != null) {
                    return hnfVar2;
                }
                synchronized (ete.class) {
                    hnf hnfVar3 = zzj;
                    hnfVar = hnfVar3;
                    if (hnfVar3 == null) {
                        ?? nefVar = new nef();
                        zzj = nefVar;
                        hnfVar = nefVar;
                    }
                }
                return hnfVar;
            case 6:
                return (byte) 1;
            default:
                pod.b();
            case 7:
                return null;
        }
    }

    public final void j(vse vseVar) {
        this.zzf = vseVar;
        this.zzc |= 4;
    }
}
