// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pff extends cqf {
    private static final pff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        pff pffVar = new pff();
        zzb = pffVar;
        cqf.e(pff.class, pffVar);
    }

    public static nff l() {
        return (nff) zzb.j();
    }

    public static /* synthetic */ void m(pff pffVar, int i) {
        pffVar.zzd |= 2;
        pffVar.zzf = i;
    }

    public static /* synthetic */ void n(pff pffVar, int i) {
        pffVar.zzd |= 4;
        pffVar.zzg = i;
    }

    public static /* synthetic */ void o(pff pffVar, boolean z) {
        pffVar.zzd |= 8;
        pffVar.zzh = z;
    }

    public static /* synthetic */ void p(pff pffVar, int i) {
        pffVar.zze = i - 1;
        pffVar.zzd |= 1;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", hl2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new pff();
        }
        if (i2 == 4) {
            return new nff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
