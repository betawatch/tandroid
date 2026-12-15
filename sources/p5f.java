// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p5f extends the {
    private static final p5f zzb;
    private int zzd;
    private vye zze;
    private long zzf;

    static {
        p5f p5fVar = new p5f();
        zzb = p5fVar;
        the.k(p5f.class, p5fVar);
    }

    public static /* synthetic */ void n(p5f p5fVar, vye vyeVar) {
        p5fVar.zze = vyeVar;
        p5fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(p5f p5fVar, long j) {
        p5fVar.zzd |= 2;
        p5fVar.zzf = j;
    }

    public static e5f p() {
        return (e5f) zzb.f();
    }

    @Override // the
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new p5f();
        }
        if (i2 == 4) {
            return new e5f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
