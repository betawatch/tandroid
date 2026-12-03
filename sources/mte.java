// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mte extends kde {
    private static final mte zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        mte mteVar = new mte();
        zzb = mteVar;
        kde.k(mte.class, mteVar);
    }

    public static void o(mte mteVar, kve kveVar) {
        mteVar.zzh = kveVar.a;
        mteVar.zzd |= 2;
    }

    public static /* synthetic */ void p(mte mteVar, mze mzeVar) {
        mteVar.zzf = mzeVar;
        mteVar.zze = 4;
    }

    public static /* synthetic */ void q(mte mteVar, k2f k2fVar) {
        mteVar.zzf = k2fVar;
        mteVar.zze = 3;
    }

    public static /* synthetic */ void r(mte mteVar, int i) {
        mteVar.zzg = i - 1;
        mteVar.zzd |= 1;
    }

    public static use s() {
        return (use) zzb.f();
    }

    @Override // kde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cme(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", g2e.c, sxe.class, k2f.class, mze.class, "zzh", g2e.e});
        }
        if (i2 == 3) {
            return new mte();
        }
        if (i2 == 4) {
            return new use(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final mze n() {
        return this.zze == 4 ? (mze) this.zzf : mze.o();
    }
}
