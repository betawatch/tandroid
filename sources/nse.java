// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nse extends lce {
    private static final nse zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        nse nseVar = new nse();
        zzb = nseVar;
        lce.k(nse.class, nseVar);
    }

    public static void o(nse nseVar, mue mueVar) {
        nseVar.zzh = mueVar.a;
        nseVar.zzd |= 2;
    }

    public static /* synthetic */ void p(nse nseVar, oye oyeVar) {
        nseVar.zzf = oyeVar;
        nseVar.zze = 4;
    }

    public static /* synthetic */ void q(nse nseVar, m1f m1fVar) {
        nseVar.zzf = m1fVar;
        nseVar.zze = 3;
    }

    public static /* synthetic */ void r(nse nseVar, int i) {
        nseVar.zzg = i - 1;
        nseVar.zzd |= 1;
    }

    public static vre s() {
        return (vre) zzb.f();
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", g1e.c, uwe.class, m1f.class, oye.class, "zzh", g1e.e});
        }
        if (i2 == 3) {
            return new nse();
        }
        if (i2 == 4) {
            return new vre(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final oye n() {
        return this.zze == 4 ? (oye) this.zzf : oye.o();
    }
}
