// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class okf extends puf {
    private static final okf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        okf okfVar = new okf();
        zzb = okfVar;
        puf.e(okf.class, okfVar);
    }

    public static mkf l() {
        return (mkf) zzb.j();
    }

    public static /* synthetic */ void m(okf okfVar, int i) {
        okfVar.zzd |= 2;
        okfVar.zzf = i;
    }

    public static /* synthetic */ void n(okf okfVar, int i) {
        okfVar.zze = i - 1;
        okfVar.zzd |= 1;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", ilf.y, "zzf"});
        }
        if (i2 == 3) {
            return new okf();
        }
        if (i2 == 4) {
            return new mkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
