// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qgf extends dpf {
    private static final qgf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        qgf qgfVar = new qgf();
        zzb = qgfVar;
        dpf.e(qgf.class, qgfVar);
    }

    public static ogf l() {
        return (ogf) zzb.j();
    }

    public static /* synthetic */ void m(qgf qgfVar, String str) {
        str.getClass();
        qgfVar.zzd |= 1;
        qgfVar.zze = str;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new qgf();
        }
        if (i2 == 4) {
            return new ogf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
