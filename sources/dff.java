// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dff extends dpf {
    private static final dff zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        dff dffVar = new dff();
        zzb = dffVar;
        dpf.e(dff.class, dffVar);
    }

    public static bff l() {
        return (bff) zzb.j();
    }

    public static /* synthetic */ void m(dff dffVar, int i) {
        dffVar.zzd |= 2;
        dffVar.zzf = i;
    }

    public static /* synthetic */ void n(dff dffVar, int i) {
        dffVar.zze = i - 1;
        dffVar.zzd |= 1;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", xff.y, "zzf"});
        }
        if (i2 == 3) {
            return new dff();
        }
        if (i2 == 4) {
            return new bff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
