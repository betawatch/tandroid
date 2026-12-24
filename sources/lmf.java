// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lmf extends xxf {
    private static final lmf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        lmf lmfVar = new lmf();
        zzb = lmfVar;
        xxf.e(lmf.class, lmfVar);
    }

    public static imf l() {
        return (imf) zzb.j();
    }

    public static /* synthetic */ void m(lmf lmfVar, String str) {
        str.getClass();
        lmfVar.zzd |= 1;
        lmfVar.zze = str;
    }

    public static /* synthetic */ void n(lmf lmfVar, String str) {
        str.getClass();
        lmfVar.zzd |= 2;
        lmfVar.zzf = str;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new lmf();
        }
        if (i2 == 4) {
            return new imf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
