// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hwf extends v4g {
    private static final hwf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        hwf hwfVar = new hwf();
        zzb = hwfVar;
        v4g.e(hwf.class, hwfVar);
    }

    public static fwf l() {
        return (fwf) zzb.j();
    }

    public static /* synthetic */ void m(hwf hwfVar, String str) {
        str.getClass();
        hwfVar.zzd |= 1;
        hwfVar.zze = str;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new hwf();
        }
        if (i2 == 4) {
            return new fwf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
