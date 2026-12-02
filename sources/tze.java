// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class tze extends mce {
    private static final tze zzb;
    private int zzd;
    private int zzf;
    private kde zze = yke.e;
    private String zzg = "";

    static {
        tze tzeVar = new tze();
        zzb = tzeVar;
        mce.k(tze.class, tzeVar);
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new tze();
        }
        if (i2 == 4) {
            return new nzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
