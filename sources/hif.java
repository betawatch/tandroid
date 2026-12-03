// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hif extends dqf {
    private static final hif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private gqf zzg;
    private gqf zzh;
    private lqf zzi;
    private lqf zzj;
    private int zzk;

    static {
        hif hifVar = new hif();
        zzb = hifVar;
        dqf.e(hif.class, hifVar);
    }

    public hif() {
        eqf eqfVar = eqf.d;
        this.zzg = eqfVar;
        this.zzh = eqfVar;
        zrf zrfVar = zrf.d;
        this.zzi = zrfVar;
        this.zzj = zrfVar;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", rdf.s, "zzg", "zzh", "zzi", "zzj", "zzk", gl2.r});
        }
        if (i2 == 3) {
            return new hif();
        }
        if (i2 == 4) {
            return new dke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
