// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nze extends ffe {
    private static final nze zzb;
    private int zzd;
    private int zze;

    static {
        nze nzeVar = new nze();
        zzb = nzeVar;
        ffe.k(nze.class, nzeVar);
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", b4e.g});
        }
        if (i2 == 3) {
            return new nze();
        }
        if (i2 == 4) {
            return new h2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
