// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class aoi extends asi {
    private static final aoi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private isi zzg;
    private isi zzh;
    private int zzi;

    static {
        aoi aoiVar = new aoi();
        zzb = aoiVar;
        asi.e(aoi.class, aoiVar);
    }

    public aoi() {
        wti wtiVar = wti.d;
        this.zzg = wtiVar;
        this.zzh = wtiVar;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", fk7.y, "zzf", ojh.y, "zzg", pji.class, "zzh", pji.class, "zzi", fk7.r});
        }
        if (i2 == 3) {
            return new aoi();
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
