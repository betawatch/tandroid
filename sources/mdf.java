// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mdf extends cpf {
    private static final mdf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private kpf zzi;
    private kpf zzj;
    private String zzk;

    static {
        mdf mdfVar = new mdf();
        zzb = mdfVar;
        cpf.e(mdf.class, mdfVar);
    }

    public mdf() {
        yqf yqfVar = yqf.d;
        this.zzi = yqfVar;
        this.zzj = yqfVar;
        this.zzk = "";
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", dk7.h, "zzf", "zzg", tk2.r, "zzh", "zzi", fjf.class, "zzj", fjf.class, "zzk"});
        }
        if (i2 == 3) {
            return new mdf();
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
