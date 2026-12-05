// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class m3f extends afe {
    private static final m3f zzb;
    private int zzd;
    private int zze;

    static {
        m3f m3fVar = new m3f();
        zzb = m3fVar;
        afe.k(m3f.class, m3fVar);
    }

    public static m3f n() {
        return zzb;
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", w3e.i});
        }
        if (i2 == 3) {
            return new m3f();
        }
        if (i2 == 4) {
            return new c2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
