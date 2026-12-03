// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kjf extends dqf {
    private static final kjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        kjf kjfVar = new kjf();
        zzb = kjfVar;
        dqf.e(kjf.class, kjfVar);
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", kj5.s, "zzf", "zzg", kqf.F});
        }
        if (i2 == 3) {
            return new kjf();
        }
        if (i2 == 4) {
            return new dke(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = dqfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
