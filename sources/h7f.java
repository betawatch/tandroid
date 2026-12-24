// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h7f extends gle {
    private static final h7f zzb;
    private int zzd;
    private eme zze = rte.e;
    private String zzf = "";
    private boolean zzg;

    static {
        h7f h7fVar = new h7f();
        zzb = h7fVar;
        gle.k(h7f.class, h7fVar);
    }

    public static /* synthetic */ void n(h7f h7fVar, boolean z) {
        h7fVar.zzd |= 2;
        h7fVar.zzg = z;
    }

    public static h7f o() {
        return zzb;
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", x6f.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new h7f();
        }
        if (i2 == 4) {
            return new h6f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
