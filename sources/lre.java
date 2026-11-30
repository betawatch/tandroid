// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lre extends jbe {
    private static final lre zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        lre lreVar = new lre();
        zzb = lreVar;
        jbe.k(lre.class, lreVar);
    }

    public static void o(lre lreVar, kte kteVar) {
        lreVar.zzh = kteVar.a;
        lreVar.zzd |= 2;
    }

    public static /* synthetic */ void p(lre lreVar, mxe mxeVar) {
        lreVar.zzf = mxeVar;
        lreVar.zze = 4;
    }

    public static /* synthetic */ void q(lre lreVar, k0f k0fVar) {
        lreVar.zzf = k0fVar;
        lreVar.zze = 3;
    }

    public static /* synthetic */ void r(lre lreVar, int i) {
        lreVar.zzg = i - 1;
        lreVar.zzd |= 1;
    }

    public static tqe s() {
        return (tqe) zzb.f();
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", e0e.c, sve.class, k0f.class, mxe.class, "zzh", e0e.e});
        }
        if (i2 == 3) {
            return new lre();
        }
        if (i2 == 4) {
            return new tqe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final mxe n() {
        return this.zze == 4 ? (mxe) this.zzf : mxe.o();
    }
}
