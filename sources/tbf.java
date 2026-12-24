// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tbf extends sue {
    private static final tbf zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        tbf tbfVar = new tbf();
        zzb = tbfVar;
        sue.k(tbf.class, tbfVar);
    }

    public static /* synthetic */ void n(tbf tbfVar, String str) {
        tbfVar.zzd |= 8;
        tbfVar.zzh = str;
    }

    public static /* synthetic */ void o(tbf tbfVar, String str) {
        str.getClass();
        tbfVar.zzd |= 2;
        tbfVar.zzf = str;
    }

    public static /* synthetic */ void p(tbf tbfVar, int i) {
        tbfVar.zzd |= 16;
        tbfVar.zzi = i;
    }

    public static void q(tbf tbfVar, int i) {
        tbfVar.zzg = ide.c(i);
        tbfVar.zzd |= 4;
    }

    public static /* synthetic */ void r(tbf tbfVar, int i) {
        tbfVar.zzd |= 1;
        tbfVar.zze = i;
    }

    public static abf s() {
        return (abf) zzb.f();
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", oje.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new tbf();
        }
        if (i2 == 4) {
            return new abf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
