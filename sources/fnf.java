// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fnf extends xxf {
    private static final fnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        fnf fnfVar = new fnf();
        zzb = fnfVar;
        xxf.e(fnf.class, fnfVar);
    }

    public static enf l() {
        return (enf) zzb.j();
    }

    public static /* synthetic */ void m(fnf fnfVar, int i) {
        fnfVar.zzd |= 2;
        fnfVar.zzf = i;
    }

    public static /* synthetic */ void n(fnf fnfVar, int i) {
        fnfVar.zzd |= 4;
        fnfVar.zzg = i;
    }

    public static /* synthetic */ void o(fnf fnfVar, int i) {
        fnfVar.zzd |= 8;
        fnfVar.zzh = i;
    }

    public static /* synthetic */ void p(fnf fnfVar, int i) {
        fnfVar.zzd |= 16;
        fnfVar.zzi = i;
    }

    public static /* synthetic */ void q(fnf fnfVar, int i) {
        fnfVar.zze = i - 1;
        fnfVar.zzd |= 1;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", eyf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new fnf();
        }
        if (i2 == 4) {
            return new enf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
