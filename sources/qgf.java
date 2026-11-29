// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qgf extends umf {
    private static final qgf zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        qgf qgfVar = new qgf();
        zzb = qgfVar;
        umf.e(qgf.class, qgfVar);
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            i7f i7fVar = i7f.w;
            return new rof(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", i7fVar, "zzj", i7fVar, "zzk"});
        }
        if (i2 == 3) {
            return new qgf();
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
