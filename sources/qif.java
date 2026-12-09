// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qif extends qsf {
    private static final qif zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        qif qifVar = new qif();
        zzb = qifVar;
        qsf.e(qif.class, qifVar);
    }

    public static oif l() {
        return (oif) zzb.j();
    }

    public static /* synthetic */ void m(qif qifVar, int i) {
        qifVar.zzd |= 2;
        qifVar.zzf = i;
    }

    public static /* synthetic */ void n(qif qifVar, int i) {
        qifVar.zze = i - 1;
        qifVar.zzd |= 1;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", kjf.y, "zzf"});
        }
        if (i2 == 3) {
            return new qif();
        }
        if (i2 == 4) {
            return new oif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
