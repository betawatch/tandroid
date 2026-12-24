// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class snf extends xxf {
    private static final snf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        snf snfVar = new snf();
        zzb = snfVar;
        xxf.e(snf.class, snfVar);
    }

    public static qnf l() {
        return (qnf) zzb.j();
    }

    public static /* synthetic */ void m(snf snfVar, int i) {
        snfVar.zzd |= 2;
        snfVar.zzf = i;
    }

    public static /* synthetic */ void n(snf snfVar, int i) {
        snfVar.zzd |= 4;
        snfVar.zzg = i;
    }

    public static /* synthetic */ void o(snf snfVar, int i) {
        snfVar.zzd |= 8;
        snfVar.zzh = i;
    }

    public static /* synthetic */ void p(snf snfVar, int i) {
        snfVar.zze = i - 1;
        snfVar.zzd |= 1;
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
            return new snf();
        }
        if (i2 == 4) {
            return new qnf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
