// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class coi extends asi {
    private static final coi zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        coi coiVar = new coi();
        zzb = coiVar;
        asi.e(coi.class, coiVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", rfi.y, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new coi();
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
