// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cii extends asi {
    private static final cii zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        cii ciiVar = new cii();
        zzb = ciiVar;
        asi.e(cii.class, ciiVar);
    }

    public static aii l() {
        return (aii) zzb.j();
    }

    public static /* synthetic */ void m(cii ciiVar, int i) {
        ciiVar.zzd |= 2;
        ciiVar.zzf = i;
    }

    public static /* synthetic */ void n(cii ciiVar, int i) {
        ciiVar.zze = i - 1;
        ciiVar.zzd |= 1;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", hsi.y, "zzf"});
        }
        if (i2 == 3) {
            return new cii();
        }
        if (i2 == 4) {
            return new aii(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
