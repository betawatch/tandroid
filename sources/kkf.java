// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kkf extends cpf {
    private static final kkf zzb;
    private int zzd;
    private String zze = "";
    private kpf zzf;
    private kpf zzg;
    private boolean zzh;

    static {
        kkf kkfVar = new kkf();
        zzb = kkfVar;
        cpf.e(kkf.class, kkfVar);
    }

    public kkf() {
        yqf yqfVar = yqf.d;
        this.zzf = yqfVar;
        this.zzg = yqfVar;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", mhf.class, "zzg", pgf.class, "zzh"});
        }
        if (i2 == 3) {
            return new kkf();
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
