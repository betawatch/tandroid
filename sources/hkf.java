// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hkf extends nuf {
    private static final hkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        hkf hkfVar = new hkf();
        zzb = hkfVar;
        nuf.e(hkf.class, hkfVar);
    }

    public static fkf l() {
        return (fkf) zzb.j();
    }

    public static /* synthetic */ void m(hkf hkfVar, int i) {
        hkfVar.zzd |= 2;
        hkfVar.zzf = i;
    }

    public static /* synthetic */ void n(hkf hkfVar, int i) {
        hkfVar.zzd |= 4;
        hkfVar.zzg = i;
    }

    public static /* synthetic */ void o(hkf hkfVar, int i) {
        hkfVar.zzd |= 8;
        hkfVar.zzh = i;
    }

    public static /* synthetic */ void p(hkf hkfVar, int i) {
        hkfVar.zze = i - 1;
        hkfVar.zzd |= 1;
    }

    @Override // nuf
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", am5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new hkf();
        }
        if (i2 == 4) {
            return new fkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
