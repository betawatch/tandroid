// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ini extends asi {
    private static final ini zzb;
    private int zzd;
    private String zze = "";
    private isi zzf;
    private isi zzg;
    private boolean zzh;

    static {
        ini iniVar = new ini();
        zzb = iniVar;
        asi.e(ini.class, iniVar);
    }

    public ini() {
        wti wtiVar = wti.d;
        this.zzf = wtiVar;
        this.zzg = wtiVar;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", lki.class, "zzg", pji.class, "zzh"});
        }
        if (i2 == 3) {
            return new ini();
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
