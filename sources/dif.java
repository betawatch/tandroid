// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dif extends qsf {
    private static final dif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        dif difVar = new dif();
        zzb = difVar;
        qsf.e(dif.class, difVar);
    }

    public static bif l() {
        return (bif) zzb.j();
    }

    public static /* synthetic */ void m(dif difVar, int i) {
        difVar.zzd |= 2;
        difVar.zzf = i;
    }

    public static /* synthetic */ void n(dif difVar, int i) {
        difVar.zzd |= 4;
        difVar.zzg = i;
    }

    public static /* synthetic */ void o(dif difVar, boolean z) {
        difVar.zzd |= 8;
        difVar.zzh = z;
    }

    public static /* synthetic */ void p(dif difVar, int i) {
        difVar.zze = i - 1;
        difVar.zzd |= 1;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", pl2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new dif();
        }
        if (i2 == 4) {
            return new bif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
