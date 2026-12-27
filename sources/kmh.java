// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kmh extends oqh {
    private static final kmh zzb;
    private int zzd;
    private int zze;
    private wqh zzf;
    private wqh zzg;
    private int zzh;

    static {
        kmh kmhVar = new kmh();
        zzb = kmhVar;
        oqh.e(kmh.class, kmhVar);
    }

    public kmh() {
        ksh kshVar = ksh.d;
        this.zzf = kshVar;
        this.zzg = kshVar;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", zn2.y, "zzf", qkh.class, "zzg", qkh.class, "zzh"});
        }
        if (i2 == 3) {
            return new kmh();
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
