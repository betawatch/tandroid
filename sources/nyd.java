// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nyd extends dae {
    private static final nyd zzb;
    private int zzd;
    private String zze = "";

    static {
        nyd nydVar = new nyd();
        zzb = nydVar;
        dae.k(nyd.class, nydVar);
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new nyd();
        }
        if (i2 == 4) {
            return new exd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
