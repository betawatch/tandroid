// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jnf extends xxf {
    private static final jnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        jnf jnfVar = new jnf();
        zzb = jnfVar;
        xxf.e(jnf.class, jnfVar);
    }

    public static hnf l() {
        return (hnf) zzb.j();
    }

    public static /* synthetic */ void m(jnf jnfVar, int i) {
        jnfVar.zzd |= 2;
        jnfVar.zzf = i;
    }

    public static /* synthetic */ void n(jnf jnfVar, int i) {
        jnfVar.zzd |= 4;
        jnfVar.zzg = i;
    }

    public static /* synthetic */ void o(jnf jnfVar, boolean z) {
        jnfVar.zzd |= 8;
        jnfVar.zzh = z;
    }

    public static /* synthetic */ void p(jnf jnfVar, int i) {
        jnfVar.zze = i - 1;
        jnfVar.zzd |= 1;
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
            return new jnf();
        }
        if (i2 == 4) {
            return new hnf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
