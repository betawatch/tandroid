// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dcf extends imf {
    private static final dcf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        dcf dcfVar = new dcf();
        zzb = dcfVar;
        imf.e(dcf.class, dcfVar);
    }

    public static bcf l() {
        return (bcf) zzb.j();
    }

    public static /* synthetic */ void m(dcf dcfVar, int i) {
        dcfVar.zzd |= 2;
        dcfVar.zzf = i;
    }

    public static /* synthetic */ void n(dcf dcfVar, int i) {
        dcfVar.zzd |= 4;
        dcfVar.zzg = i;
    }

    public static /* synthetic */ void o(dcf dcfVar, int i) {
        dcfVar.zzd |= 8;
        dcfVar.zzh = i;
    }

    public static /* synthetic */ void p(dcf dcfVar, int i) {
        dcfVar.zze = i - 1;
        dcfVar.zzd |= 1;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", og5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new dcf();
        }
        if (i2 == 4) {
            return new bcf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
