// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b2f extends yfe {
    private static final b2f zzb;
    private int zzd;
    private wge zze = koe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        b2f b2fVar = new b2f();
        zzb = b2fVar;
        yfe.k(b2f.class, b2fVar);
    }

    public static /* synthetic */ void n(b2f b2fVar, boolean z) {
        b2fVar.zzd |= 2;
        b2fVar.zzg = z;
    }

    public static b2f o() {
        return zzb;
    }

    @Override // yfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qoe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", r1f.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new b2f();
        }
        if (i2 == 4) {
            return new b1f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
