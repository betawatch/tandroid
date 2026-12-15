// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v3f extends the {
    private static final v3f zzb;
    private int zzd;
    private rie zze = fqe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        v3f v3fVar = new v3f();
        zzb = v3fVar;
        the.k(v3f.class, v3fVar);
    }

    public static /* synthetic */ void n(v3f v3fVar, boolean z) {
        v3fVar.zzd |= 2;
        v3fVar.zzg = z;
    }

    public static v3f o() {
        return zzb;
    }

    @Override // the
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lqe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", l3f.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new v3f();
        }
        if (i2 == 4) {
            return new v2f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
