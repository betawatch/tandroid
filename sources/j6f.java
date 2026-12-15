// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j6f extends jhe {
    private static final j6f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        j6f j6fVar = new j6f();
        zzb = j6fVar;
        jhe.k(j6f.class, j6fVar);
    }

    public static /* synthetic */ void n(j6f j6fVar, boolean z) {
        j6fVar.zzd |= 8;
        j6fVar.zzh = z;
    }

    public static /* synthetic */ void o(j6f j6fVar, int i) {
        j6fVar.zzd |= 16;
        j6fVar.zzi = i;
    }

    public static /* synthetic */ void p(j6f j6fVar, long j) {
        j6fVar.zzd |= 4;
        j6fVar.zzg = j;
    }

    public static /* synthetic */ void q(j6f j6fVar) {
        j6fVar.zzd |= 2;
        j6fVar.zzf = true;
    }

    public static b6f r() {
        return (b6f) zzb.f();
    }

    @Override // jhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new j6f();
        }
        if (i2 == 4) {
            return new b6f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
