// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ehf extends jte {
    private static final ehf zzb;
    private int zzd;
    private kaf zze;
    private long zzf;

    static {
        ehf ehfVar = new ehf();
        zzb = ehfVar;
        jte.k(ehf.class, ehfVar);
    }

    public static /* synthetic */ void n(ehf ehfVar, kaf kafVar) {
        ehfVar.zze = kafVar;
        ehfVar.zzd |= 1;
    }

    public static /* synthetic */ void o(ehf ehfVar, long j) {
        ehfVar.zzd |= 2;
        ehfVar.zzf = j;
    }

    public static tgf p() {
        return (tgf) zzb.f();
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ehf();
        }
        if (i2 == 4) {
            return new tgf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
