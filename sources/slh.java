// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class slh extends oqh {
    private static final slh zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private wqh zzg = ksh.d;

    static {
        slh slhVar = new slh();
        zzb = slhVar;
        oqh.e(slh.class, slhVar);
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", vlh.class});
        }
        if (i2 == 3) {
            return new slh();
        }
        if (i2 == 4) {
            return new okh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
