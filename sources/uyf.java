// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uyf extends h7g {
    private static final uyf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        uyf uyfVar = new uyf();
        zzb = uyfVar;
        h7g.e(uyf.class, uyfVar);
    }

    public static syf l() {
        return (syf) zzb.j();
    }

    public static /* synthetic */ void m(uyf uyfVar, String str) {
        str.getClass();
        uyfVar.zzd |= 1;
        uyfVar.zze = str;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new uyf();
        }
        if (i2 == 4) {
            return new syf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
