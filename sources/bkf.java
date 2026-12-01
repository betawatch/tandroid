// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bkf extends cpf {
    private static final bkf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        bkf bkfVar = new bkf();
        zzb = bkfVar;
        cpf.e(bkf.class, bkfVar);
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            qi5 qi5Var = qi5.w;
            return new zqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", qi5Var, "zzf", qi5Var});
        }
        if (i2 == 3) {
            return new bkf();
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
