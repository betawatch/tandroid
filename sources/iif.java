// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class iif extends jte {
    private static final iif zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        iif iifVar = new iif();
        zzb = iifVar;
        jte.k(iif.class, iifVar);
    }

    public static /* synthetic */ void n(iif iifVar, boolean z) {
        iifVar.zzd |= 8;
        iifVar.zzh = z;
    }

    public static /* synthetic */ void o(iif iifVar) {
        iifVar.zzd |= 16;
        iifVar.zzi = 0;
    }

    public static /* synthetic */ void p(iif iifVar, long j) {
        iifVar.zzd |= 4;
        iifVar.zzg = j;
    }

    public static /* synthetic */ void q(iif iifVar) {
        iifVar.zzd |= 2;
        iifVar.zzf = true;
    }

    public static aif r() {
        return (aif) zzb.f();
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new iif();
        }
        if (i2 == 4) {
            return new aif(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
