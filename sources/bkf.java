// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bkf extends puf {
    private static final bkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        bkf bkfVar = new bkf();
        zzb = bkfVar;
        puf.e(bkf.class, bkfVar);
    }

    public static akf l() {
        return (akf) zzb.j();
    }

    public static /* synthetic */ void m(bkf bkfVar, int i) {
        bkfVar.zzd |= 2;
        bkfVar.zzf = i;
    }

    public static /* synthetic */ void n(bkf bkfVar, int i) {
        bkfVar.zzd |= 4;
        bkfVar.zzg = i;
    }

    public static /* synthetic */ void o(bkf bkfVar, boolean z) {
        bkfVar.zzd |= 8;
        bkfVar.zzh = z;
    }

    public static /* synthetic */ void p(bkf bkfVar, int i) {
        bkfVar.zze = i - 1;
        bkfVar.zzd |= 1;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new bkf();
        }
        if (i2 == 4) {
            return new akf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
