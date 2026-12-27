// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gkh extends oqh {
    private static final gkh zzb;
    private int zzd;
    private long zze;
    private uqh zzf;
    private uqh zzg;

    static {
        gkh gkhVar = new gkh();
        zzb = gkhVar;
        oqh.e(gkh.class, gkhVar);
    }

    public gkh() {
        srh srhVar = srh.d;
        this.zzf = srhVar;
        this.zzg = srhVar;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new gkh();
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
