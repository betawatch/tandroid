// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ebf extends umf {
    private static final ebf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private cnf zzi;
    private cnf zzj;
    private String zzk;

    static {
        ebf ebfVar = new ebf();
        zzb = ebfVar;
        umf.e(ebf.class, ebfVar);
    }

    public ebf() {
        qof qofVar = qof.d;
        this.zzi = qofVar;
        this.zzj = qofVar;
        this.zzk = "";
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", vi7.h, "zzf", "zzg", yk2.r, "zzh", "zzi", xgf.class, "zzj", xgf.class, "zzk"});
        }
        if (i2 == 3) {
            return new ebf();
        }
        if (i2 == 4) {
            return new vge(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
