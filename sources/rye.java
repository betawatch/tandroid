// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rye extends p9e {
    private static final rye zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        rye ryeVar = new rye();
        zzb = ryeVar;
        p9e.k(rye.class, ryeVar);
    }

    public static /* synthetic */ void n(rye ryeVar, boolean z) {
        ryeVar.zzd |= 8;
        ryeVar.zzh = z;
    }

    public static /* synthetic */ void o(rye ryeVar) {
        ryeVar.zzd |= 16;
        ryeVar.zzi = 0;
    }

    public static /* synthetic */ void p(rye ryeVar, long j) {
        ryeVar.zzd |= 4;
        ryeVar.zzg = j;
    }

    public static /* synthetic */ void q(rye ryeVar) {
        ryeVar.zzd |= 2;
        ryeVar.zzf = true;
    }

    public static jye r() {
        return (jye) zzb.f();
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new rye();
        }
        if (i2 == 4) {
            return new jye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
