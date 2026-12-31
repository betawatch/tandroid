// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tli extends asi {
    private static final tli zzb;
    private int zzd;
    private long zze;
    private gsi zzf;
    private gsi zzg;

    static {
        tli tliVar = new tli();
        zzb = tliVar;
        asi.e(tli.class, tliVar);
    }

    public tli() {
        eti etiVar = eti.d;
        this.zzf = etiVar;
        this.zzg = etiVar;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new tli();
        }
        if (i2 == 4) {
            return new fmh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
