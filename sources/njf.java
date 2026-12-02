// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class njf extends dqf {
    private static final njf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        njf njfVar = new njf();
        zzb = njfVar;
        dqf.e(njf.class, njfVar);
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
            return new njf();
        }
        if (i2 == 4) {
            return new dke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
