// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class knf extends xxf {
    private static final knf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        knf knfVar = new knf();
        zzb = knfVar;
        xxf.e(knf.class, knfVar);
    }

    public static inf l() {
        return (inf) zzb.j();
    }

    public static /* synthetic */ void m(knf knfVar, int i) {
        knfVar.zzd |= 2;
        knfVar.zzf = i;
    }

    public static /* synthetic */ void n(knf knfVar, int i) {
        knfVar.zzd |= 4;
        knfVar.zzg = i;
    }

    public static /* synthetic */ void o(knf knfVar, boolean z) {
        knfVar.zzd |= 8;
        knfVar.zzh = z;
    }

    public static /* synthetic */ void p(knf knfVar, int i) {
        knfVar.zze = i - 1;
        knfVar.zzd |= 1;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new knf();
        }
        if (i2 == 4) {
            return new inf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
