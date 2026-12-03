// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class k2f extends kde {
    private static final k2f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        k2f k2fVar = new k2f();
        zzb = k2fVar;
        kde.k(k2f.class, k2fVar);
    }

    public static /* synthetic */ void n(k2f k2fVar, boolean z) {
        k2fVar.zzd |= 8;
        k2fVar.zzh = z;
    }

    public static /* synthetic */ void o(k2f k2fVar, int i) {
        k2fVar.zzd |= 16;
        k2fVar.zzi = i;
    }

    public static /* synthetic */ void p(k2f k2fVar, long j) {
        k2fVar.zzd |= 4;
        k2fVar.zzg = j;
    }

    public static /* synthetic */ void q(k2f k2fVar) {
        k2fVar.zzd |= 2;
        k2fVar.zzf = true;
    }

    public static c2f r() {
        return (c2f) zzb.f();
    }

    @Override // kde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cme(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new k2f();
        }
        if (i2 == 4) {
            return new c2f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
