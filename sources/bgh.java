// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bgh extends oqh {
    private static final bgh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        bgh bghVar = new bgh();
        zzb = bghVar;
        oqh.e(bgh.class, bghVar);
    }

    public static zfh l() {
        return (zfh) zzb.j();
    }

    public static /* synthetic */ void m(bgh bghVar, int i) {
        bghVar.zzd |= 2;
        bghVar.zzf = i;
    }

    public static /* synthetic */ void n(bgh bghVar, int i) {
        bghVar.zzd |= 4;
        bghVar.zzg = i;
    }

    public static /* synthetic */ void o(bgh bghVar, boolean z) {
        bghVar.zzd |= 8;
        bghVar.zzh = z;
    }

    public static /* synthetic */ void p(bgh bghVar, int i) {
        bghVar.zze = i - 1;
        bghVar.zzd |= 1;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", ju7.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new bgh();
        }
        if (i2 == 4) {
            return new zfh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
