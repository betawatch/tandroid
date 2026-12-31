// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class exh extends ofh {
    private static final exh zzb;

    static {
        exh exhVar = new exh();
        zzb = exhVar;
        ofh.k(exh.class, exhVar);
    }

    public static exh n() {
        return zzb;
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new exh();
        }
        if (i2 == 4) {
            return new q2h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
