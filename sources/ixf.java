// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ixf extends h7g {
    private static final ixf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ixf ixfVar = new ixf();
        zzb = ixfVar;
        h7g.e(ixf.class, ixfVar);
    }

    public static gxf l() {
        return (gxf) zzb.j();
    }

    public static /* synthetic */ void m(ixf ixfVar, int i) {
        ixfVar.zzd |= 2;
        ixfVar.zzf = i;
    }

    public static /* synthetic */ void n(ixf ixfVar, int i) {
        ixfVar.zze = i - 1;
        ixfVar.zzd |= 1;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", o7g.y, "zzf"});
        }
        if (i2 == 3) {
            return new ixf();
        }
        if (i2 == 4) {
            return new gxf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
