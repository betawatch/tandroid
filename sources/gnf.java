// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gnf extends xxf {
    private static final gnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        gnf gnfVar = new gnf();
        zzb = gnfVar;
        xxf.e(gnf.class, gnfVar);
    }

    public static fnf l() {
        return (fnf) zzb.j();
    }

    public static /* synthetic */ void m(gnf gnfVar, int i) {
        gnfVar.zzd |= 2;
        gnfVar.zzf = i;
    }

    public static /* synthetic */ void n(gnf gnfVar, int i) {
        gnfVar.zzd |= 4;
        gnfVar.zzg = i;
    }

    public static /* synthetic */ void o(gnf gnfVar, int i) {
        gnfVar.zzd |= 8;
        gnfVar.zzh = i;
    }

    public static /* synthetic */ void p(gnf gnfVar, int i) {
        gnfVar.zzd |= 16;
        gnfVar.zzi = i;
    }

    public static /* synthetic */ void q(gnf gnfVar, int i) {
        gnfVar.zze = i - 1;
        gnfVar.zzd |= 1;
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
            return new gnf();
        }
        if (i2 == 4) {
            return new fnf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
