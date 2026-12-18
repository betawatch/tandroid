// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class quf extends v4g {
    private static final quf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        quf qufVar = new quf();
        zzb = qufVar;
        v4g.e(quf.class, qufVar);
    }

    public static ouf l() {
        return (ouf) zzb.j();
    }

    public static /* synthetic */ void m(quf qufVar, int i) {
        qufVar.zzd |= 2;
        qufVar.zzf = i;
    }

    public static /* synthetic */ void n(quf qufVar, int i) {
        qufVar.zzd |= 4;
        qufVar.zzg = i;
    }

    public static /* synthetic */ void o(quf qufVar, int i) {
        qufVar.zzd |= 8;
        qufVar.zzh = i;
    }

    public static /* synthetic */ void p(quf qufVar, int i) {
        qufVar.zze = i - 1;
        qufVar.zzd |= 1;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", ewe.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new quf();
        }
        if (i2 == 4) {
            return new ouf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
