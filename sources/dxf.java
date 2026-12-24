// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dxf extends h7g {
    private static final dxf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        dxf dxfVar = new dxf();
        zzb = dxfVar;
        h7g.e(dxf.class, dxfVar);
    }

    public static bxf l() {
        return (bxf) zzb.j();
    }

    public static /* synthetic */ void m(dxf dxfVar, int i) {
        dxfVar.zzd |= 2;
        dxfVar.zzf = i;
    }

    public static /* synthetic */ void n(dxf dxfVar, int i) {
        dxfVar.zzd |= 4;
        dxfVar.zzg = i;
    }

    public static /* synthetic */ void o(dxf dxfVar, int i) {
        dxfVar.zzd |= 8;
        dxfVar.zzh = i;
    }

    public static /* synthetic */ void p(dxf dxfVar, int i) {
        dxfVar.zze = i - 1;
        dxfVar.zzd |= 1;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", sye.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new dxf();
        }
        if (i2 == 4) {
            return new bxf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
