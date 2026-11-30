// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rbf extends imf {
    private static final rbf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        rbf rbfVar = new rbf();
        zzb = rbfVar;
        imf.e(rbf.class, rbfVar);
    }

    public static pbf l() {
        return (pbf) zzb.j();
    }

    public static /* synthetic */ void m(rbf rbfVar, int i) {
        rbfVar.zzd |= 2;
        rbfVar.zzf = i;
    }

    public static /* synthetic */ void n(rbf rbfVar, int i) {
        rbfVar.zzd |= 4;
        rbfVar.zzg = i;
    }

    public static /* synthetic */ void o(rbf rbfVar, int i) {
        rbfVar.zzd |= 8;
        rbfVar.zzh = i;
    }

    public static /* synthetic */ void p(rbf rbfVar, int i) {
        rbfVar.zzd |= 16;
        rbfVar.zzi = i;
    }

    public static /* synthetic */ void q(rbf rbfVar, int i) {
        rbfVar.zze = i - 1;
        rbfVar.zzd |= 1;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", pmf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new rbf();
        }
        if (i2 == 4) {
            return new pbf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
