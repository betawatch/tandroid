// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rnf extends xxf {
    private static final rnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        rnf rnfVar = new rnf();
        zzb = rnfVar;
        xxf.e(rnf.class, rnfVar);
    }

    public static pnf l() {
        return (pnf) zzb.j();
    }

    public static /* synthetic */ void m(rnf rnfVar, int i) {
        rnfVar.zzd |= 2;
        rnfVar.zzf = i;
    }

    public static /* synthetic */ void n(rnf rnfVar, int i) {
        rnfVar.zzd |= 4;
        rnfVar.zzg = i;
    }

    public static /* synthetic */ void o(rnf rnfVar, int i) {
        rnfVar.zzd |= 8;
        rnfVar.zzh = i;
    }

    public static /* synthetic */ void p(rnf rnfVar, int i) {
        rnfVar.zze = i - 1;
        rnfVar.zzd |= 1;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", nm5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new rnf();
        }
        if (i2 == 4) {
            return new pnf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
