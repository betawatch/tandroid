// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lwg extends a8h {
    private static final lwg zzb;
    private int zzd;
    private String zze = "";

    static {
        lwg lwgVar = new lwg();
        zzb = lwgVar;
        a8h.k(lwg.class, lwgVar);
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new lwg();
        }
        if (i2 == 4) {
            return new cvg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
