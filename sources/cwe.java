// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cwe extends afe {
    private static final cwe zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        cwe cweVar = new cwe();
        zzb = cweVar;
        afe.k(cwe.class, cweVar);
    }

    public static /* synthetic */ void n(cwe cweVar, String str) {
        cweVar.zzd |= 8;
        cweVar.zzh = str;
    }

    public static /* synthetic */ void o(cwe cweVar, String str) {
        str.getClass();
        cweVar.zzd |= 2;
        cweVar.zzf = str;
    }

    public static /* synthetic */ void p(cwe cweVar, int i) {
        cweVar.zzd |= 16;
        cweVar.zzi = i;
    }

    public static void q(cwe cweVar, int i) {
        cweVar.zzg = wub.e(i);
        cweVar.zzd |= 4;
    }

    public static /* synthetic */ void r(cwe cweVar, int i) {
        cweVar.zzd |= 1;
        cweVar.zze = i;
    }

    public static jve s() {
        return (jve) zzb.f();
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", w3e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new cwe();
        }
        if (i2 == 4) {
            return new jve(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
