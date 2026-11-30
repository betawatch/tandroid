// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pcf extends aof {
    private static final pcf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        pcf pcfVar = new pcf();
        zzb = pcfVar;
        aof.e(pcf.class, pcfVar);
    }

    public static mcf l() {
        return (mcf) zzb.j();
    }

    public static /* synthetic */ void m(pcf pcfVar, String str) {
        str.getClass();
        pcfVar.zzd |= 1;
        pcfVar.zze = str;
    }

    public static /* synthetic */ void n(pcf pcfVar, String str) {
        str.getClass();
        pcfVar.zzd |= 2;
        pcfVar.zzf = str;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new pcf();
        }
        if (i2 == 4) {
            return new mcf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
