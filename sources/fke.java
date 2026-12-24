// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fke extends q6f {
    private static final fke zzg;
    private static volatile gff zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        fke fkeVar = new fke();
        zzg = fkeVar;
        q6f.g(fke.class, fkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new fke();
            case 2:
                return new dke(zzg);
            case 3:
                return new vff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", fme.h, "zze", fme.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                gff gffVar2 = zzh;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (fke.class) {
                    gff gffVar3 = zzh;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzh = l6fVar;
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
