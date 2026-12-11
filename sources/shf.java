// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class shf extends isf {
    private static final shf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        shf shfVar = new shf();
        zzb = shfVar;
        isf.e(shf.class, shfVar);
    }

    public static qhf l() {
        return (qhf) zzb.j();
    }

    public static /* synthetic */ void m(shf shfVar, int i) {
        shfVar.zzd |= 2;
        shfVar.zzf = i;
    }

    public static /* synthetic */ void n(shf shfVar, int i) {
        shfVar.zzd |= 4;
        shfVar.zzg = i;
    }

    public static /* synthetic */ void o(shf shfVar, int i) {
        shfVar.zzd |= 8;
        shfVar.zzh = i;
    }

    public static /* synthetic */ void p(shf shfVar, int i) {
        shfVar.zzd |= 16;
        shfVar.zzi = i;
    }

    public static /* synthetic */ void q(shf shfVar, int i) {
        shfVar.zze = i - 1;
        shfVar.zzd |= 1;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", psf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new shf();
        }
        if (i2 == 4) {
            return new qhf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
