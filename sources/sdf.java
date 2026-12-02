// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sdf extends dpf {
    private static final sdf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        sdf sdfVar = new sdf();
        zzb = sdfVar;
        dpf.e(sdf.class, sdfVar);
    }

    public static pdf l() {
        return (pdf) zzb.j();
    }

    public static /* synthetic */ void m(sdf sdfVar, String str) {
        str.getClass();
        sdfVar.zzd |= 1;
        sdfVar.zze = str;
    }

    public static /* synthetic */ void n(sdf sdfVar, String str) {
        str.getClass();
        sdfVar.zzd |= 2;
        sdfVar.zzf = str;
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
            return new sdf();
        }
        if (i2 == 4) {
            return new pdf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
