// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class clf extends cpf {
    private static final clf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private kpf zzg;
    private kpf zzh;
    private int zzi;

    static {
        clf clfVar = new clf();
        zzb = clfVar;
        cpf.e(clf.class, clfVar);
    }

    public clf() {
        yqf yqfVar = yqf.d;
        this.zzg = yqfVar;
        this.zzh = yqfVar;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", tk2.y, "zzf", qi5.y, "zzg", pgf.class, "zzh", pgf.class, "zzi", tk2.r});
        }
        if (i2 == 3) {
            return new clf();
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
