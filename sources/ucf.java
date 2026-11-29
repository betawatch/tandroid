// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ucf extends umf {
    private static final ucf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ucf ucfVar = new ucf();
        zzb = ucfVar;
        umf.e(ucf.class, ucfVar);
    }

    public static scf l() {
        return (scf) zzb.j();
    }

    public static /* synthetic */ void m(ucf ucfVar, int i) {
        ucfVar.zzd |= 2;
        ucfVar.zzf = i;
    }

    public static /* synthetic */ void n(ucf ucfVar, int i) {
        ucfVar.zze = i - 1;
        ucfVar.zzd |= 1;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", odf.y, "zzf"});
        }
        if (i2 == 3) {
            return new ucf();
        }
        if (i2 == 4) {
            return new scf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
