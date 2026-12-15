// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jkf extends puf {
    private static final jkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        jkf jkfVar = new jkf();
        zzb = jkfVar;
        puf.e(jkf.class, jkfVar);
    }

    public static hkf l() {
        return (hkf) zzb.j();
    }

    public static /* synthetic */ void m(jkf jkfVar, int i) {
        jkfVar.zzd |= 2;
        jkfVar.zzf = i;
    }

    public static /* synthetic */ void n(jkf jkfVar, int i) {
        jkfVar.zzd |= 4;
        jkfVar.zzg = i;
    }

    public static /* synthetic */ void o(jkf jkfVar, int i) {
        jkfVar.zzd |= 8;
        jkfVar.zzh = i;
    }

    public static /* synthetic */ void p(jkf jkfVar, int i) {
        jkfVar.zze = i - 1;
        jkfVar.zzd |= 1;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", cm5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new jkf();
        }
        if (i2 == 4) {
            return new hkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
