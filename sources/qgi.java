// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qgi extends asi {
    private static final qgi zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        qgi qgiVar = new qgi();
        zzb = qgiVar;
        asi.e(qgi.class, qgiVar);
    }

    public static ogi l() {
        return (ogi) zzb.j();
    }

    public static /* synthetic */ void m(qgi qgiVar, String str) {
        str.getClass();
        qgiVar.zzd |= 1;
        qgiVar.zze = str;
    }

    public static /* synthetic */ void n(qgi qgiVar, String str) {
        str.getClass();
        qgiVar.zzd |= 2;
        qgiVar.zzf = str;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new qgi();
        }
        if (i2 == 4) {
            return new ogi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
