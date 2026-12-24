// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mmf extends xxf {
    private static final mmf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        mmf mmfVar = new mmf();
        zzb = mmfVar;
        xxf.e(mmf.class, mmfVar);
    }

    public static jmf l() {
        return (jmf) zzb.j();
    }

    public static /* synthetic */ void m(mmf mmfVar, String str) {
        str.getClass();
        mmfVar.zzd |= 1;
        mmfVar.zze = str;
    }

    public static /* synthetic */ void n(mmf mmfVar, String str) {
        str.getClass();
        mmfVar.zzd |= 2;
        mmfVar.zzf = str;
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
            return new mmf();
        }
        if (i2 == 4) {
            return new jmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
