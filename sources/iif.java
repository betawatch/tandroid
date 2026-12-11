// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class iif extends isf {
    private static final iif zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        iif iifVar = new iif();
        zzb = iifVar;
        isf.e(iif.class, iifVar);
    }

    public static gif l() {
        return (gif) zzb.j();
    }

    public static /* synthetic */ void m(iif iifVar, int i) {
        iifVar.zzd |= 2;
        iifVar.zzf = i;
    }

    public static /* synthetic */ void n(iif iifVar, int i) {
        iifVar.zze = i - 1;
        iifVar.zzd |= 1;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", cjf.y, "zzf"});
        }
        if (i2 == 3) {
            return new iif();
        }
        if (i2 == 4) {
            return new gif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
