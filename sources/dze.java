// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dze extends mce {
    private static final dze zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private vve zzg;
    private hwe zzh;

    static {
        dze dzeVar = new dze();
        zzb = dzeVar;
        mce.k(dze.class, dzeVar);
    }

    public static /* synthetic */ void n(dze dzeVar, ore oreVar) {
        dzeVar.zzf = oreVar;
        dzeVar.zze = 2;
    }

    public static /* synthetic */ void o(dze dzeVar, ose oseVar) {
        dzeVar.zzf = oseVar;
        dzeVar.zze = 3;
    }

    public static /* synthetic */ void p(dze dzeVar, fue fueVar) {
        fueVar.getClass();
        dzeVar.zzf = fueVar;
        dzeVar.zze = 7;
    }

    public static /* synthetic */ void q(dze dzeVar, vve vveVar) {
        vveVar.getClass();
        dzeVar.zzg = vveVar;
        dzeVar.zzd |= 1;
    }

    public static /* synthetic */ void r(dze dzeVar, j0f j0fVar) {
        dzeVar.zzf = j0fVar;
        dzeVar.zze = 8;
    }

    public static /* synthetic */ void s(dze dzeVar, y0f y0fVar) {
        dzeVar.zzf = y0fVar;
        dzeVar.zze = 4;
    }

    public static vye t() {
        return (vye) zzb.f();
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", ore.class, ose.class, y0f.class, fve.class, "zzh", fue.class, j0f.class});
        }
        if (i2 == 3) {
            return new dze();
        }
        if (i2 == 4) {
            return new vye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
