// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d1f extends afe {
    private static final d1f zzb;
    private int zzd;
    private yfe zze = lne.e;
    private String zzf = "";
    private boolean zzg;

    static {
        d1f d1fVar = new d1f();
        zzb = d1fVar;
        afe.k(d1f.class, d1fVar);
    }

    public static /* synthetic */ void n(d1f d1fVar, boolean z) {
        d1fVar.zzd |= 2;
        d1fVar.zzg = z;
    }

    public static d1f o() {
        return zzb;
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", t0f.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new d1f();
        }
        if (i2 == 4) {
            return new d0f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
