// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qyf extends v4g {
    private static final qyf zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        qyf qyfVar = new qyf();
        zzb = qyfVar;
        v4g.e(qyf.class, qyfVar);
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            pvf pvfVar = pvf.w;
            return new s6g(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", pvfVar, "zzj", pvfVar, "zzk"});
        }
        if (i2 == 3) {
            return new qyf();
        }
        if (i2 == 4) {
            return new vye(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
