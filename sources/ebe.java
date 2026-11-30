// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ebe extends uwe {
    private static final ebe zzi;
    private static volatile j5f zzj;
    private int zzc;
    private lae zzd;
    private zae zze;
    private vae zzf;
    private int zzg;
    private boolean zzh;

    static {
        ebe ebeVar = new ebe();
        zzi = ebeVar;
        uwe.g(ebe.class, ebeVar);
    }

    public static dbe k() {
        return (dbe) ((qwe) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new ebe();
            case 2:
                return new dbe(zzi);
            case 3:
                return new y5f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                j5f j5fVar2 = zzj;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (ebe.class) {
                    j5f j5fVar3 = zzj;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzj = pweVar;
                        j5fVar = pweVar;
                    }
                }
                return j5fVar;
            case 6:
                return (byte) 1;
            default:
                p4d.b();
            case 7:
                return null;
        }
    }

    public final void j(vae vaeVar) {
        this.zzf = vaeVar;
        this.zzc |= 4;
    }
}
