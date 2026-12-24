// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i7f extends gle {
    private static final i7f zzb;
    private int zzd;
    private eme zze = rte.e;
    private String zzf = "";
    private boolean zzg;

    static {
        i7f i7fVar = new i7f();
        zzb = i7fVar;
        gle.k(i7f.class, i7fVar);
    }

    public static /* synthetic */ void n(i7f i7fVar, boolean z) {
        i7fVar.zzd |= 2;
        i7fVar.zzg = z;
    }

    public static i7f o() {
        return zzb;
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", y6f.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new i7f();
        }
        if (i2 == 4) {
            return new i6f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
