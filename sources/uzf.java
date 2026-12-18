// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uzf extends v4g {
    private static final uzf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        uzf uzfVar = new uzf();
        zzb = uzfVar;
        v4g.e(uzf.class, uzfVar);
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            ewe eweVar = ewe.s;
            return new s6g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", eweVar, "zzf", eweVar});
        }
        if (i2 == 3) {
            return new uzf();
        }
        if (i2 == 4) {
            return new vyf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
