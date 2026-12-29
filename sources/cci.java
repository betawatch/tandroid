// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cci extends pki {
    private static final cci zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        cci cciVar = new cci();
        zzb = cciVar;
        pki.e(cci.class, cciVar);
    }

    public static aci l() {
        return (aci) zzb.j();
    }

    public static /* synthetic */ void m(cci cciVar, String str) {
        str.getClass();
        cciVar.zzd |= 1;
        cciVar.zze = str;
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new cci();
        }
        if (i2 == 4) {
            return new aci(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
