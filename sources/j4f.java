// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j4f extends the {
    private static final j4f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private b1f zzg;
    private n1f zzh;

    static {
        j4f j4fVar = new j4f();
        zzb = j4fVar;
        the.k(j4f.class, j4fVar);
    }

    public static /* synthetic */ void n(j4f j4fVar, vwe vweVar) {
        j4fVar.zzf = vweVar;
        j4fVar.zze = 2;
    }

    public static /* synthetic */ void o(j4f j4fVar, vxe vxeVar) {
        j4fVar.zzf = vxeVar;
        j4fVar.zze = 3;
    }

    public static /* synthetic */ void p(j4f j4fVar, lze lzeVar) {
        lzeVar.getClass();
        j4fVar.zzf = lzeVar;
        j4fVar.zze = 7;
    }

    public static /* synthetic */ void q(j4f j4fVar, b1f b1fVar) {
        b1fVar.getClass();
        j4fVar.zzg = b1fVar;
        j4fVar.zzd |= 1;
    }

    public static /* synthetic */ void r(j4f j4fVar, p5f p5fVar) {
        j4fVar.zzf = p5fVar;
        j4fVar.zze = 8;
    }

    public static /* synthetic */ void s(j4f j4fVar, e6f e6fVar) {
        j4fVar.zzf = e6fVar;
        j4fVar.zze = 4;
    }

    public static b4f t() {
        return (b4f) zzb.f();
    }

    @Override // the
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lqe(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", vwe.class, vxe.class, e6f.class, l0f.class, "zzh", lze.class, p5f.class});
        }
        if (i2 == 3) {
            return new j4f();
        }
        if (i2 == 4) {
            return new b4f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
