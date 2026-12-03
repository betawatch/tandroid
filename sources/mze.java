// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mze extends kde {
    private static final mze zzb;
    private int zzd;
    private iee zze = wle.e;
    private String zzf = "";
    private boolean zzg;

    static {
        mze mzeVar = new mze();
        zzb = mzeVar;
        kde.k(mze.class, mzeVar);
    }

    public static /* synthetic */ void n(mze mzeVar, boolean z) {
        mzeVar.zzd |= 2;
        mzeVar.zzg = z;
    }

    public static mze o() {
        return zzb;
    }

    @Override // kde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cme(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", cze.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new mze();
        }
        if (i2 == 4) {
            return new mye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
