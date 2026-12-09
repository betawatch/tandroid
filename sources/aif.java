// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class aif extends qsf {
    private static final aif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        aif aifVar = new aif();
        zzb = aifVar;
        qsf.e(aif.class, aifVar);
    }

    public static yhf l() {
        return (yhf) zzb.j();
    }

    public static /* synthetic */ void m(aif aifVar, int i) {
        aifVar.zzd |= 2;
        aifVar.zzf = i;
    }

    public static /* synthetic */ void n(aif aifVar, int i) {
        aifVar.zzd |= 4;
        aifVar.zzg = i;
    }

    public static /* synthetic */ void o(aif aifVar, int i) {
        aifVar.zzd |= 8;
        aifVar.zzh = i;
    }

    public static /* synthetic */ void p(aif aifVar, int i) {
        aifVar.zzd |= 16;
        aifVar.zzi = i;
    }

    public static /* synthetic */ void q(aif aifVar, int i) {
        aifVar.zze = i - 1;
        aifVar.zzd |= 1;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", xsf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new aif();
        }
        if (i2 == 4) {
            return new yhf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
