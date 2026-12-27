// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rhh extends oqh {
    private static final rhh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private long zzg;

    static {
        rhh rhhVar = new rhh();
        zzb = rhhVar;
        oqh.e(rhh.class, rhhVar);
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001စ\u0000\u0002:\u0000\u00035\u0000\u00048\u0000", new Object[]{"zzf", "zze", "zzd", "zzg"});
        }
        if (i2 == 3) {
            return new rhh();
        }
        if (i2 == 4) {
            return new pkg(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
