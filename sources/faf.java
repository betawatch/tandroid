// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class faf extends gle {
    private static final faf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        faf fafVar = new faf();
        zzb = fafVar;
        gle.k(faf.class, fafVar);
    }

    public static /* synthetic */ void n(faf fafVar, boolean z) {
        fafVar.zzd |= 8;
        fafVar.zzh = z;
    }

    public static /* synthetic */ void o(faf fafVar) {
        fafVar.zzd |= 16;
        fafVar.zzi = 0;
    }

    public static /* synthetic */ void p(faf fafVar, long j) {
        fafVar.zzd |= 4;
        fafVar.zzg = j;
    }

    public static /* synthetic */ void q(faf fafVar) {
        fafVar.zzd |= 2;
        fafVar.zzf = true;
    }

    public static x9f r() {
        return (x9f) zzb.f();
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new faf();
        }
        if (i2 == 4) {
            return new x9f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
