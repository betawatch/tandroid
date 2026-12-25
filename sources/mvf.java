// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mvf extends y5g {
    private static final mvf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        mvf mvfVar = new mvf();
        zzb = mvfVar;
        y5g.e(mvf.class, mvfVar);
    }

    public static kvf l() {
        return (kvf) zzb.j();
    }

    public static /* synthetic */ void m(mvf mvfVar, int i) {
        mvfVar.zzd |= 2;
        mvfVar.zzf = i;
    }

    public static /* synthetic */ void n(mvf mvfVar, int i) {
        mvfVar.zzd |= 4;
        mvfVar.zzg = i;
    }

    public static /* synthetic */ void o(mvf mvfVar, boolean z) {
        mvfVar.zzd |= 8;
        mvfVar.zzh = z;
    }

    public static /* synthetic */ void p(mvf mvfVar, int i) {
        mvfVar.zze = i - 1;
        mvfVar.zzd |= 1;
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", zt7.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new mvf();
        }
        if (i2 == 4) {
            return new kvf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
