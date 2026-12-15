// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class r5f extends vhe {
    private static final r5f zzb;
    private int zzd;
    private xye zze;
    private long zzf;

    static {
        r5f r5fVar = new r5f();
        zzb = r5fVar;
        vhe.k(r5f.class, r5fVar);
    }

    public static /* synthetic */ void n(r5f r5fVar, xye xyeVar) {
        r5fVar.zze = xyeVar;
        r5fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(r5f r5fVar, long j) {
        r5fVar.zzd |= 2;
        r5fVar.zzf = j;
    }

    public static g5f p() {
        return (g5f) zzb.f();
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new r5f();
        }
        if (i2 == 4) {
            return new g5f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
