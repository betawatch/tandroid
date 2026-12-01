// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tkf extends cpf {
    private static final tkf zzb;
    private int zzd;
    private String zze = "";

    static {
        tkf tkfVar = new tkf();
        zzb = tkfVar;
        cpf.e(tkf.class, tkfVar);
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new tkf();
        }
        if (i2 == 4) {
            return new djf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
