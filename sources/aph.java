// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aph extends a8h {
    private static final aph zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        aph aphVar = new aph();
        zzb = aphVar;
        a8h.k(aph.class, aphVar);
    }

    public static /* synthetic */ void n(aph aphVar, String str) {
        aphVar.zzd |= 8;
        aphVar.zzh = str;
    }

    public static /* synthetic */ void o(aph aphVar, String str) {
        str.getClass();
        aphVar.zzd |= 2;
        aphVar.zzf = str;
    }

    public static /* synthetic */ void p(aph aphVar, int i) {
        aphVar.zzd |= 16;
        aphVar.zzi = i;
    }

    public static void q(aph aphVar, int i) {
        aphVar.zzg = zkg.c(i);
        aphVar.zzd |= 4;
    }

    public static /* synthetic */ void r(aph aphVar, int i) {
        aphVar.zzd |= 1;
        aphVar.zze = i;
    }

    public static hoh s() {
        return (hoh) zzb.f();
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", wwg.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new aph();
        }
        if (i2 == 4) {
            return new hoh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
