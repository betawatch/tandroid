// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class elf extends cpf {
    private static final elf zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        elf elfVar = new elf();
        zzb = elfVar;
        cpf.e(elf.class, elfVar);
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", mge.x, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new elf();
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
