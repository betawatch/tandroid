// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iuf extends v4g {
    private static final iuf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        iuf iufVar = new iuf();
        zzb = iufVar;
        v4g.e(iuf.class, iufVar);
    }

    public static guf l() {
        return (guf) zzb.j();
    }

    public static /* synthetic */ void m(iuf iufVar, int i) {
        iufVar.zzd |= 2;
        iufVar.zzf = i;
    }

    public static /* synthetic */ void n(iuf iufVar, int i) {
        iufVar.zzd |= 4;
        iufVar.zzg = i;
    }

    public static /* synthetic */ void o(iuf iufVar, boolean z) {
        iufVar.zzd |= 8;
        iufVar.zzh = z;
    }

    public static /* synthetic */ void p(iuf iufVar, int i) {
        iufVar.zze = i - 1;
        iufVar.zzd |= 1;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bt7.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new iuf();
        }
        if (i2 == 4) {
            return new guf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
