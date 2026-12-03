// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cgf extends cqf {
    private static final cgf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        cgf cgfVar = new cgf();
        zzb = cgfVar;
        cqf.e(cgf.class, cgfVar);
    }

    public static agf l() {
        return (agf) zzb.j();
    }

    public static /* synthetic */ void m(cgf cgfVar, int i) {
        cgfVar.zzd |= 2;
        cgfVar.zzf = i;
    }

    public static /* synthetic */ void n(cgf cgfVar, int i) {
        cgfVar.zze = i - 1;
        cgfVar.zzd |= 1;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", wgf.y, "zzf"});
        }
        if (i2 == 3) {
            return new cgf();
        }
        if (i2 == 4) {
            return new agf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
