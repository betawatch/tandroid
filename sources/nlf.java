// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nlf extends buf {
    private static final nlf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        nlf nlfVar = new nlf();
        zzb = nlfVar;
        buf.e(nlf.class, nlfVar);
    }

    public static llf l() {
        return (llf) zzb.j();
    }

    public static /* synthetic */ void m(nlf nlfVar, String str) {
        str.getClass();
        nlfVar.zzd |= 1;
        nlfVar.zze = str;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new nlf();
        }
        if (i2 == 4) {
            return new llf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
