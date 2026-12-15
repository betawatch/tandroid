// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f5f extends jhe {
    private static final f5f zzb;
    private int zzd;
    private lye zze;
    private long zzf;

    static {
        f5f f5fVar = new f5f();
        zzb = f5fVar;
        jhe.k(f5f.class, f5fVar);
    }

    public static /* synthetic */ void n(f5f f5fVar, lye lyeVar) {
        f5fVar.zze = lyeVar;
        f5fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(f5f f5fVar, long j) {
        f5fVar.zzd |= 2;
        f5fVar.zzf = j;
    }

    public static u4f p() {
        return (u4f) zzb.f();
    }

    @Override // jhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new f5f();
        }
        if (i2 == 4) {
            return new u4f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
