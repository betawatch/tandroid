// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class aye extends jbe {
    private static final aye zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private sue zzg;
    private eve zzh;

    static {
        aye ayeVar = new aye();
        zzb = ayeVar;
        jbe.k(aye.class, ayeVar);
    }

    public static /* synthetic */ void n(aye ayeVar, lqe lqeVar) {
        ayeVar.zzf = lqeVar;
        ayeVar.zze = 2;
    }

    public static /* synthetic */ void o(aye ayeVar, lre lreVar) {
        ayeVar.zzf = lreVar;
        ayeVar.zze = 3;
    }

    public static /* synthetic */ void p(aye ayeVar, cte cteVar) {
        cteVar.getClass();
        ayeVar.zzf = cteVar;
        ayeVar.zze = 7;
    }

    public static /* synthetic */ void q(aye ayeVar, sue sueVar) {
        sueVar.getClass();
        ayeVar.zzg = sueVar;
        ayeVar.zzd |= 1;
    }

    public static /* synthetic */ void r(aye ayeVar, gze gzeVar) {
        ayeVar.zzf = gzeVar;
        ayeVar.zze = 8;
    }

    public static /* synthetic */ void s(aye ayeVar, vze vzeVar) {
        ayeVar.zzf = vzeVar;
        ayeVar.zze = 4;
    }

    public static sxe t() {
        return (sxe) zzb.f();
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", lqe.class, lre.class, vze.class, cue.class, "zzh", cte.class, gze.class});
        }
        if (i2 == 3) {
            return new aye();
        }
        if (i2 == 4) {
            return new sxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
