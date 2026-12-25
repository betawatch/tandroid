// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ivf extends y5g {
    private static final ivf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ivf ivfVar = new ivf();
        zzb = ivfVar;
        y5g.e(ivf.class, ivfVar);
    }

    public static gvf l() {
        return (gvf) zzb.j();
    }

    public static /* synthetic */ void m(ivf ivfVar, int i) {
        ivfVar.zzd |= 2;
        ivfVar.zzf = i;
    }

    public static /* synthetic */ void n(ivf ivfVar, int i) {
        ivfVar.zzd |= 4;
        ivfVar.zzg = i;
    }

    public static /* synthetic */ void o(ivf ivfVar, int i) {
        ivfVar.zzd |= 8;
        ivfVar.zzh = i;
    }

    public static /* synthetic */ void p(ivf ivfVar, int i) {
        ivfVar.zzd |= 16;
        ivfVar.zzi = i;
    }

    public static /* synthetic */ void q(ivf ivfVar, int i) {
        ivfVar.zze = i - 1;
        ivfVar.zzd |= 1;
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", xr5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ivf();
        }
        if (i2 == 4) {
            return new gvf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
