// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kjf extends xrf {
    private static final kjf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        kjf kjfVar = new kjf();
        zzb = kjfVar;
        xrf.e(kjf.class, kjfVar);
    }

    public static ijf l() {
        return (ijf) zzb.j();
    }

    public static /* synthetic */ void m(kjf kjfVar, String str) {
        str.getClass();
        kjfVar.zzd |= 1;
        kjfVar.zze = str;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new kjf();
        }
        if (i2 == 4) {
            return new ijf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
