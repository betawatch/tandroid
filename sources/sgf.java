// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sgf extends xrf {
    private static final sgf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        sgf sgfVar = new sgf();
        zzb = sgfVar;
        xrf.e(sgf.class, sgfVar);
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003᠌\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", ll2.s, "zzh"});
        }
        if (i2 == 3) {
            return new sgf();
        }
        if (i2 == 4) {
            return new xle(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
