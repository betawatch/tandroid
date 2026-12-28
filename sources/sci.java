// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sci extends vgi {
    private static final sci zzb;
    private int zzd;
    private int zze;
    private dhi zzf;
    private dhi zzg;
    private int zzh;

    static {
        sci sciVar = new sci();
        zzb = sciVar;
        vgi.e(sci.class, sciVar);
    }

    public sci() {
        rii riiVar = rii.d;
        this.zzf = riiVar;
        this.zzg = riiVar;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", kl2.y, "zzf", yai.class, "zzg", yai.class, "zzh"});
        }
        if (i2 == 3) {
            return new sci();
        }
        if (i2 == 4) {
            return new wai(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
