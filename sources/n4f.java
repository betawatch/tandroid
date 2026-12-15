// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n4f extends xhe {
    private static final n4f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private f1f zzg;
    private r1f zzh;

    static {
        n4f n4fVar = new n4f();
        zzb = n4fVar;
        xhe.k(n4f.class, n4fVar);
    }

    public static /* synthetic */ void n(n4f n4fVar, zwe zweVar) {
        n4fVar.zzf = zweVar;
        n4fVar.zze = 2;
    }

    public static /* synthetic */ void o(n4f n4fVar, zxe zxeVar) {
        n4fVar.zzf = zxeVar;
        n4fVar.zze = 3;
    }

    public static /* synthetic */ void p(n4f n4fVar, pze pzeVar) {
        pzeVar.getClass();
        n4fVar.zzf = pzeVar;
        n4fVar.zze = 7;
    }

    public static /* synthetic */ void q(n4f n4fVar, f1f f1fVar) {
        f1fVar.getClass();
        n4fVar.zzg = f1fVar;
        n4fVar.zzd |= 1;
    }

    public static /* synthetic */ void r(n4f n4fVar, t5f t5fVar) {
        n4fVar.zzf = t5fVar;
        n4fVar.zze = 8;
    }

    public static /* synthetic */ void s(n4f n4fVar, i6f i6fVar) {
        n4fVar.zzf = i6fVar;
        n4fVar.zze = 4;
    }

    public static f4f t() {
        return (f4f) zzb.f();
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zwe.class, zxe.class, i6f.class, p0f.class, "zzh", pze.class, t5f.class});
        }
        if (i2 == 3) {
            return new n4f();
        }
        if (i2 == 4) {
            return new f4f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
