// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class elf extends xrf {
    private static final elf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        elf elfVar = new elf();
        zzb = elfVar;
        xrf.e(elf.class, elfVar);
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", zj5.s, "zzf", "zzg", esf.F});
        }
        if (i2 == 3) {
            return new elf();
        }
        if (i2 == 4) {
            return new xle(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = xrfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
