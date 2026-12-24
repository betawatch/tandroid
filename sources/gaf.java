// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gaf extends gle {
    private static final gaf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        gaf gafVar = new gaf();
        zzb = gafVar;
        gle.k(gaf.class, gafVar);
    }

    public static /* synthetic */ void n(gaf gafVar, boolean z) {
        gafVar.zzd |= 8;
        gafVar.zzh = z;
    }

    public static /* synthetic */ void o(gaf gafVar) {
        gafVar.zzd |= 16;
        gafVar.zzi = 0;
    }

    public static /* synthetic */ void p(gaf gafVar, long j) {
        gafVar.zzd |= 4;
        gafVar.zzg = j;
    }

    public static /* synthetic */ void q(gaf gafVar) {
        gafVar.zzd |= 2;
        gafVar.zzf = true;
    }

    public static y9f r() {
        return (y9f) zzb.f();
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
            return new gaf();
        }
        if (i2 == 4) {
            return new y9f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
