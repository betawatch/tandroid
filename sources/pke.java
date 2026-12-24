// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pke extends q6f {
    private static final pke zzj;
    private static volatile gff zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        pke pkeVar = new pke();
        zzj = pkeVar;
        q6f.g(pke.class, pkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new pke();
            case 2:
                return new dke(zzj);
            case 3:
                return new vff(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", fme.f, "zze", fme.e, "zzf", fme.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                gff gffVar2 = zzk;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (pke.class) {
                    gff gffVar3 = zzk;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzk = l6fVar;
                        gffVar = l6fVar;
                    }
                }
                return gffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }
}
