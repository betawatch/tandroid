// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class swe extends rfe {
    private static final swe zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        swe sweVar = new swe();
        zzb = sweVar;
        rfe.k(swe.class, sweVar);
    }

    public static /* synthetic */ void n(swe sweVar, String str) {
        sweVar.zzd |= 8;
        sweVar.zzh = str;
    }

    public static /* synthetic */ void o(swe sweVar, String str) {
        str.getClass();
        sweVar.zzd |= 2;
        sweVar.zzf = str;
    }

    public static /* synthetic */ void p(swe sweVar, int i) {
        sweVar.zzd |= 16;
        sweVar.zzi = i;
    }

    public static void q(swe sweVar, int i) {
        sweVar.zzg = gwb.e(i);
        sweVar.zzd |= 4;
    }

    public static /* synthetic */ void r(swe sweVar, int i) {
        sweVar.zzd |= 1;
        sweVar.zze = i;
    }

    public static zve s() {
        return (zve) zzb.f();
    }

    @Override // rfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ioe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", n4e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new swe();
        }
        if (i2 == 4) {
            return new zve(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
