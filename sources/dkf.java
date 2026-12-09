// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dkf extends qsf {
    private static final dkf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        dkf dkfVar = new dkf();
        zzb = dkfVar;
        qsf.e(dkf.class, dkfVar);
    }

    public static bkf l() {
        return (bkf) zzb.j();
    }

    public static /* synthetic */ void m(dkf dkfVar, String str) {
        str.getClass();
        dkfVar.zzd |= 1;
        dkfVar.zze = str;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new dkf();
        }
        if (i2 == 4) {
            return new bkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
