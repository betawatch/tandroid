// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fkf extends luf {
    private static final fkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        fkf fkfVar = new fkf();
        zzb = fkfVar;
        luf.e(fkf.class, fkfVar);
    }

    public static dkf l() {
        return (dkf) zzb.j();
    }

    public static /* synthetic */ void m(fkf fkfVar, int i) {
        fkfVar.zzd |= 2;
        fkfVar.zzf = i;
    }

    public static /* synthetic */ void n(fkf fkfVar, int i) {
        fkfVar.zzd |= 4;
        fkfVar.zzg = i;
    }

    public static /* synthetic */ void o(fkf fkfVar, int i) {
        fkfVar.zzd |= 8;
        fkfVar.zzh = i;
    }

    public static /* synthetic */ void p(fkf fkfVar, int i) {
        fkfVar.zze = i - 1;
        fkfVar.zzd |= 1;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", zl5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new fkf();
        }
        if (i2 == 4) {
            return new dkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
