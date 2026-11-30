// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hhf extends aof {
    private static final hhf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        hhf hhfVar = new hhf();
        zzb = hhfVar;
        aof.e(hhf.class, hhfVar);
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", sh5.s, "zzf", "zzg", hof.F});
        }
        if (i2 == 3) {
            return new hhf();
        }
        if (i2 == 4) {
            return new bie(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = aofVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
