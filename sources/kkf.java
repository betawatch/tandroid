// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kkf extends luf {
    private static final kkf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        kkf kkfVar = new kkf();
        zzb = kkfVar;
        luf.e(kkf.class, kkfVar);
    }

    public static ikf l() {
        return (ikf) zzb.j();
    }

    public static /* synthetic */ void m(kkf kkfVar, int i) {
        kkfVar.zzd |= 2;
        kkfVar.zzf = i;
    }

    public static /* synthetic */ void n(kkf kkfVar, int i) {
        kkfVar.zze = i - 1;
        kkfVar.zzd |= 1;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", elf.y, "zzf"});
        }
        if (i2 == 3) {
            return new kkf();
        }
        if (i2 == 4) {
            return new ikf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
