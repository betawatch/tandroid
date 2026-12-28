// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class psh extends g4h {
    private static final psh zzb;
    private int zzd;
    private int zze;

    static {
        psh pshVar = new psh();
        zzb = pshVar;
        g4h.k(psh.class, pshVar);
    }

    public static psh n() {
        return zzb;
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", btg.i});
        }
        if (i2 == 3) {
            return new psh();
        }
        if (i2 == 4) {
            return new hrg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
