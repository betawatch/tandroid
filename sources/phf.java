// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class phf extends cqf {
    private static final phf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        phf phfVar = new phf();
        zzb = phfVar;
        cqf.e(phf.class, phfVar);
    }

    public static nhf l() {
        return (nhf) zzb.j();
    }

    public static /* synthetic */ void m(phf phfVar, String str) {
        str.getClass();
        phfVar.zzd |= 1;
        phfVar.zze = str;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new phf();
        }
        if (i2 == 4) {
            return new nhf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
