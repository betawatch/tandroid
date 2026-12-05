// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class b4f extends afe {
    private static final b4f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        b4f b4fVar = new b4f();
        zzb = b4fVar;
        afe.k(b4f.class, b4fVar);
    }

    public static /* synthetic */ void n(b4f b4fVar, boolean z) {
        b4fVar.zzd |= 8;
        b4fVar.zzh = z;
    }

    public static /* synthetic */ void o(b4f b4fVar, int i) {
        b4fVar.zzd |= 16;
        b4fVar.zzi = i;
    }

    public static /* synthetic */ void p(b4f b4fVar, long j) {
        b4fVar.zzd |= 4;
        b4fVar.zzg = j;
    }

    public static /* synthetic */ void q(b4f b4fVar) {
        b4fVar.zzd |= 2;
        b4fVar.zzf = true;
    }

    public static t3f r() {
        return (t3f) zzb.f();
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new b4f();
        }
        if (i2 == 4) {
            return new t3f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
