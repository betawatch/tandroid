// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pif extends cpf {
    private static final pif zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private int zzg;

    static {
        pif pifVar = new pif();
        zzb = pifVar;
        cpf.e(pif.class, pifVar);
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", dk7.s, "zzf", "zzg", lof.h});
        }
        if (i2 == 3) {
            return new pif();
        }
        if (i2 == 4) {
            return new dje(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
