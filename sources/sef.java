// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sef extends dqf {
    private static final sef zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        sef sefVar = new sef();
        zzb = sefVar;
        dqf.e(sef.class, sefVar);
    }

    public static pef l() {
        return (pef) zzb.j();
    }

    public static /* synthetic */ void m(sef sefVar, String str) {
        str.getClass();
        sefVar.zzd |= 1;
        sefVar.zze = str;
    }

    public static /* synthetic */ void n(sef sefVar, String str) {
        str.getClass();
        sefVar.zzd |= 2;
        sefVar.zzf = str;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new sef();
        }
        if (i2 == 4) {
            return new pef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
