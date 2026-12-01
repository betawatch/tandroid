// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cff extends cpf {
    private static final cff zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        cff cffVar = new cff();
        zzb = cffVar;
        cpf.e(cff.class, cffVar);
    }

    public static aff l() {
        return (aff) zzb.j();
    }

    public static /* synthetic */ void m(cff cffVar, int i) {
        cffVar.zzd |= 2;
        cffVar.zzf = i;
    }

    public static /* synthetic */ void n(cff cffVar, int i) {
        cffVar.zze = i - 1;
        cffVar.zzd |= 1;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", wff.y, "zzf"});
        }
        if (i2 == 3) {
            return new cff();
        }
        if (i2 == 4) {
            return new aff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
