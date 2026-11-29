// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cif extends umf {
    private static final cif zzb;
    private int zzd;
    private String zze = "";
    private cnf zzf;
    private cnf zzg;
    private boolean zzh;

    static {
        cif cifVar = new cif();
        zzb = cifVar;
        umf.e(cif.class, cifVar);
    }

    public cif() {
        qof qofVar = qof.d;
        this.zzf = qofVar;
        this.zzg = qofVar;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", eff.class, "zzg", hef.class, "zzh"});
        }
        if (i2 == 3) {
            return new cif();
        }
        if (i2 == 4) {
            return new vgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
