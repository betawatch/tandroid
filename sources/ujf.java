// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ujf extends luf {
    private static final ujf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ujf ujfVar = new ujf();
        zzb = ujfVar;
        luf.e(ujf.class, ujfVar);
    }

    public static sjf l() {
        return (sjf) zzb.j();
    }

    public static /* synthetic */ void m(ujf ujfVar, int i) {
        ujfVar.zzd |= 2;
        ujfVar.zzf = i;
    }

    public static /* synthetic */ void n(ujf ujfVar, int i) {
        ujfVar.zzd |= 4;
        ujfVar.zzg = i;
    }

    public static /* synthetic */ void o(ujf ujfVar, int i) {
        ujfVar.zzd |= 8;
        ujfVar.zzh = i;
    }

    public static /* synthetic */ void p(ujf ujfVar, int i) {
        ujfVar.zzd |= 16;
        ujfVar.zzi = i;
    }

    public static /* synthetic */ void q(ujf ujfVar, int i) {
        ujfVar.zze = i - 1;
        ujfVar.zzd |= 1;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", suf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ujf();
        }
        if (i2 == 4) {
            return new sjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
