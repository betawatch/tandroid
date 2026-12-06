// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hwe extends ffe {
    private static final hwe zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        hwe hweVar = new hwe();
        zzb = hweVar;
        ffe.k(hwe.class, hweVar);
    }

    public static /* synthetic */ void n(hwe hweVar, String str) {
        hweVar.zzd |= 8;
        hweVar.zzh = str;
    }

    public static /* synthetic */ void o(hwe hweVar, String str) {
        str.getClass();
        hweVar.zzd |= 2;
        hweVar.zzf = str;
    }

    public static /* synthetic */ void p(hwe hweVar, int i) {
        hweVar.zzd |= 16;
        hweVar.zzi = i;
    }

    public static void q(hwe hweVar, int i) {
        hweVar.zzg = pvb.e(i);
        hweVar.zzd |= 4;
    }

    public static /* synthetic */ void r(hwe hweVar, int i) {
        hweVar.zzd |= 1;
        hweVar.zze = i;
    }

    public static ove s() {
        return (ove) zzb.f();
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", b4e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new hwe();
        }
        if (i2 == 4) {
            return new ove(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
