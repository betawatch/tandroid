// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qxe extends yfe {
    private static final qxe zzb;

    static {
        qxe qxeVar = new qxe();
        zzb = qxeVar;
        yfe.k(qxe.class, qxeVar);
    }

    public static qxe n() {
        return zzb;
    }

    @Override // yfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qoe(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new qxe();
        }
        if (i2 == 4) {
            return new a3e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
