// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rbi extends vgi {
    private static final rbi zzb;
    private int zzd;
    private dhi zze;
    private dhi zzf;
    private gci zzg;

    static {
        rbi rbiVar = new rbi();
        zzb = rbiVar;
        vgi.e(rbi.class, rbiVar);
    }

    public rbi() {
        rii riiVar = rii.d;
        this.zze = riiVar;
        this.zzf = riiVar;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", pci.class, "zzf", e8i.class, "zzg"});
        }
        if (i2 == 3) {
            return new rbi();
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
