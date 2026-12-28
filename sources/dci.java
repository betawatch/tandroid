// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dci extends vgi {
    private static final dci zzb;
    private int zzd;
    private String zze = "";
    private dhi zzf;
    private dhi zzg;
    private boolean zzh;

    static {
        dci dciVar = new dci();
        zzb = dciVar;
        vgi.e(dci.class, dciVar);
    }

    public dci() {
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
            return new sii(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", f9i.class, "zzg", j8i.class, "zzh"});
        }
        if (i2 == 3) {
            return new dci();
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
