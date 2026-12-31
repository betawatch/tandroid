// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dmi extends asi {
    private static final dmi zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        dmi dmiVar = new dmi();
        zzb = dmiVar;
        asi.e(dmi.class, dmiVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new dmi();
        }
        if (i2 == 4) {
            return new bmi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
