// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jlh extends oqh {
    private static final jlh zzb;
    private int zzd;
    private wqh zze;
    private wqh zzf;
    private ylh zzg;

    static {
        jlh jlhVar = new jlh();
        zzb = jlhVar;
        oqh.e(jlh.class, jlhVar);
    }

    public jlh() {
        ksh kshVar = ksh.d;
        this.zze = kshVar;
        this.zzf = kshVar;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", hmh.class, "zzf", whh.class, "zzg"});
        }
        if (i2 == 3) {
            return new jlh();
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
