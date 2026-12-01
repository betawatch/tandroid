// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i0f extends lce {
    private static final i0f zzb;
    private int zzd;
    private nte zze;
    private long zzf;

    static {
        i0f i0fVar = new i0f();
        zzb = i0fVar;
        lce.k(i0f.class, i0fVar);
    }

    public static /* synthetic */ void n(i0f i0fVar, nte nteVar) {
        i0fVar.zze = nteVar;
        i0fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(i0f i0fVar, long j) {
        i0fVar.zzd |= 2;
        i0fVar.zzf = j;
    }

    public static xze p() {
        return (xze) zzb.f();
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new i0f();
        }
        if (i2 == 4) {
            return new xze(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
