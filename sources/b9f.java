// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b9f extends gle {
    private static final b9f zzb;
    private int zzd;
    private h2f zze;
    private long zzf;

    static {
        b9f b9fVar = new b9f();
        zzb = b9fVar;
        gle.k(b9f.class, b9fVar);
    }

    public static /* synthetic */ void n(b9f b9fVar, h2f h2fVar) {
        b9fVar.zze = h2fVar;
        b9fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(b9f b9fVar, long j) {
        b9fVar.zzd |= 2;
        b9fVar.zzf = j;
    }

    public static q8f p() {
        return (q8f) zzb.f();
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
            return new b9f();
        }
        if (i2 == 4) {
            return new q8f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
