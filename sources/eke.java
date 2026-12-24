// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class eke extends q6f {
    private static final x7f zzd = new eod((byte) 2);
    private static final eke zze;
    private static volatile gff zzf;
    private c8f zzc = q6f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [eod, x7f] */
    static {
        eke ekeVar = new eke();
        zze = ekeVar;
        q6f.g(eke.class, ekeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new eke();
            case 2:
                return new dke(zze);
            case 3:
                return new vff(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", fme.h});
            case 4:
                return zze;
            case 5:
                gff gffVar2 = zzf;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (eke.class) {
                    gff gffVar3 = zzf;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zzf = l6fVar;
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
