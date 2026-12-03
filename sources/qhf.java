// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qhf extends dqf {
    private static final qhf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        qhf qhfVar = new qhf();
        zzb = qhfVar;
        dqf.e(qhf.class, qhfVar);
    }

    public static ohf l() {
        return (ohf) zzb.j();
    }

    public static /* synthetic */ void m(qhf qhfVar, String str) {
        str.getClass();
        qhfVar.zzd |= 1;
        qhfVar.zze = str;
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
            return new qhf();
        }
        if (i2 == 4) {
            return new ohf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
