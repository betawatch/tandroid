// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sve extends rfe {
    private static final sve zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        sve sveVar = new sve();
        zzb = sveVar;
        rfe.k(sve.class, sveVar);
    }

    public static void o(sve sveVar, qxe qxeVar) {
        sveVar.zzh = qxeVar.a;
        sveVar.zzd |= 2;
    }

    public static /* synthetic */ void p(sve sveVar, s1f s1fVar) {
        sveVar.zzf = s1fVar;
        sveVar.zze = 4;
    }

    public static /* synthetic */ void q(sve sveVar, q4f q4fVar) {
        sveVar.zzf = q4fVar;
        sveVar.zze = 3;
    }

    public static /* synthetic */ void r(sve sveVar, int i) {
        sveVar.zzg = i - 1;
        sveVar.zzd |= 1;
    }

    public static ave s() {
        return (ave) zzb.f();
    }

    @Override // rfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ioe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", n4e.c, yze.class, q4f.class, s1f.class, "zzh", n4e.e});
        }
        if (i2 == 3) {
            return new sve();
        }
        if (i2 == 4) {
            return new ave(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final s1f n() {
        return this.zze == 4 ? (s1f) this.zzf : s1f.o();
    }
}
