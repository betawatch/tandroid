// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gef extends dse {
    private static final gef zzb;
    private int zzd;
    private bte zze = p0f.e;
    private String zzf = "";
    private boolean zzg;

    static {
        gef gefVar = new gef();
        zzb = gefVar;
        dse.k(gef.class, gefVar);
    }

    public static /* synthetic */ void n(gef gefVar, boolean z) {
        gefVar.zzd |= 2;
        gefVar.zzg = z;
    }

    public static gef o() {
        return zzb;
    }

    @Override // dse
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v0f(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", wdf.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new gef();
        }
        if (i2 == 4) {
            return new gdf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
