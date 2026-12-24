// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gke extends q6f {
    private static final gke zzd;
    private static volatile gff zze;
    private n8f zzc = xff.d;

    static {
        gke gkeVar = new gke();
        zzd = gkeVar;
        q6f.g(gke.class, gkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [gff, java.lang.Object] */
    @Override // q6f
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new gke();
            case 2:
                return new dke(zzd);
            case 3:
                return new vff(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", yke.class});
            case 4:
                return zzd;
            case 5:
                gff gffVar2 = zze;
                if (gffVar2 != null) {
                    return gffVar2;
                }
                synchronized (gke.class) {
                    gff gffVar3 = zze;
                    gffVar = gffVar3;
                    if (gffVar3 == null) {
                        ?? l6fVar = new l6f();
                        zze = l6fVar;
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
