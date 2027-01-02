// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jhi extends tri {
    private static final jhi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        jhi jhiVar = new jhi();
        zzb = jhiVar;
        tri.e(jhi.class, jhiVar);
    }

    public static hhi l() {
        return (hhi) zzb.j();
    }

    public static /* synthetic */ void m(jhi jhiVar, int i) {
        jhiVar.zzd |= 2;
        jhiVar.zzf = i;
    }

    public static /* synthetic */ void n(jhi jhiVar, int i) {
        jhiVar.zzd |= 4;
        jhiVar.zzg = i;
    }

    public static /* synthetic */ void o(jhi jhiVar, boolean z) {
        jhiVar.zzd |= 8;
        jhiVar.zzh = z;
    }

    public static /* synthetic */ void p(jhi jhiVar, int i) {
        jhiVar.zze = i - 1;
        jhiVar.zzd |= 1;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", qh7.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new jhi();
        }
        if (i2 == 4) {
            return new hhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
