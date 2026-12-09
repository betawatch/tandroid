// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fhf extends qsf {
    private static final fhf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        fhf fhfVar = new fhf();
        zzb = fhfVar;
        qsf.e(fhf.class, fhfVar);
    }

    public static chf l() {
        return (chf) zzb.j();
    }

    public static /* synthetic */ void m(fhf fhfVar, String str) {
        str.getClass();
        fhfVar.zzd |= 1;
        fhfVar.zze = str;
    }

    public static /* synthetic */ void n(fhf fhfVar, String str) {
        str.getClass();
        fhfVar.zzd |= 2;
        fhfVar.zzf = str;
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
            return new fhf();
        }
        if (i2 == 4) {
            return new chf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
