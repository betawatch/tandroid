// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class c9f extends gle {
    private static final c9f zzb;
    private int zzd;
    private h2f zze;
    private long zzf;

    static {
        c9f c9fVar = new c9f();
        zzb = c9fVar;
        gle.k(c9f.class, c9fVar);
    }

    public static /* synthetic */ void n(c9f c9fVar, h2f h2fVar) {
        c9fVar.zze = h2fVar;
        c9fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(c9f c9fVar, long j) {
        c9fVar.zzd |= 2;
        c9fVar.zzf = j;
    }

    public static r8f p() {
        return (r8f) zzb.f();
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new c9f();
        }
        if (i2 == 4) {
            return new r8f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
