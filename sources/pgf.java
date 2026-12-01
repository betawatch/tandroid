// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pgf extends cpf {
    private static final pgf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        pgf pgfVar = new pgf();
        zzb = pgfVar;
        cpf.e(pgf.class, pgfVar);
    }

    public static ngf l() {
        return (ngf) zzb.j();
    }

    public static /* synthetic */ void m(pgf pgfVar, String str) {
        str.getClass();
        pgfVar.zzd |= 1;
        pgfVar.zze = str;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new pgf();
        }
        if (i2 == 4) {
            return new ngf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
