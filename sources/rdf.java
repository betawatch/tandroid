// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rdf extends cpf {
    private static final rdf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        rdf rdfVar = new rdf();
        zzb = rdfVar;
        cpf.e(rdf.class, rdfVar);
    }

    public static odf l() {
        return (odf) zzb.j();
    }

    public static /* synthetic */ void m(rdf rdfVar, String str) {
        str.getClass();
        rdfVar.zzd |= 1;
        rdfVar.zze = str;
    }

    public static /* synthetic */ void n(rdf rdfVar, String str) {
        str.getClass();
        rdfVar.zzd |= 2;
        rdfVar.zzf = str;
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
            return new rdf();
        }
        if (i2 == 4) {
            return new odf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
