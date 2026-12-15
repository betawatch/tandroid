// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class t5f extends xhe {
    private static final t5f zzb;
    private int zzd;
    private zye zze;
    private long zzf;

    static {
        t5f t5fVar = new t5f();
        zzb = t5fVar;
        xhe.k(t5f.class, t5fVar);
    }

    public static /* synthetic */ void n(t5f t5fVar, zye zyeVar) {
        t5fVar.zze = zyeVar;
        t5fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(t5f t5fVar, long j) {
        t5fVar.zzd |= 2;
        t5fVar.zzf = j;
    }

    public static i5f p() {
        return (i5f) zzb.f();
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new t5f();
        }
        if (i2 == 4) {
            return new i5f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
