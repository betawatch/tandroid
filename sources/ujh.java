// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ujh extends oqh {
    private static final ujh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        ujh ujhVar = new ujh();
        zzb = ujhVar;
        oqh.e(ujh.class, ujhVar);
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", yhg.r, "zzf", "zzg", sr5.y});
        }
        if (i2 == 3) {
            return new ujh();
        }
        if (i2 == 4) {
            return new pkg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = oqhVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
