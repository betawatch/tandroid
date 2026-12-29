// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class auh extends a8h {
    private static final auh zzb;
    private int zzd;
    private y8h zze = kgh.e;
    private String zzf = "";
    private boolean zzg;

    static {
        auh auhVar = new auh();
        zzb = auhVar;
        a8h.k(auh.class, auhVar);
    }

    public static /* synthetic */ void n(auh auhVar, boolean z) {
        auhVar.zzd |= 2;
        auhVar.zzg = z;
    }

    public static auh o() {
        return zzb;
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", qth.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new auh();
        }
        if (i2 == 4) {
            return new ath(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
