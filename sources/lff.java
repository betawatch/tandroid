// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lff extends cqf {
    private static final lff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        lff lffVar = new lff();
        zzb = lffVar;
        cqf.e(lff.class, lffVar);
    }

    public static jff l() {
        return (jff) zzb.j();
    }

    public static /* synthetic */ void m(lff lffVar, int i) {
        lffVar.zzd |= 2;
        lffVar.zzf = i;
    }

    public static /* synthetic */ void n(lff lffVar, int i) {
        lffVar.zzd |= 4;
        lffVar.zzg = i;
    }

    public static /* synthetic */ void o(lff lffVar, int i) {
        lffVar.zzd |= 8;
        lffVar.zzh = i;
    }

    public static /* synthetic */ void p(lff lffVar, int i) {
        lffVar.zzd |= 16;
        lffVar.zzi = i;
    }

    public static /* synthetic */ void q(lff lffVar, int i) {
        lffVar.zze = i - 1;
        lffVar.zzd |= 1;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", jqf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new lff();
        }
        if (i2 == 4) {
            return new jff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
