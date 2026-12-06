// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f4f extends ffe {
    private static final f4f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        f4f f4fVar = new f4f();
        zzb = f4fVar;
        ffe.k(f4f.class, f4fVar);
    }

    public static /* synthetic */ void n(f4f f4fVar, boolean z) {
        f4fVar.zzd |= 8;
        f4fVar.zzh = z;
    }

    public static /* synthetic */ void o(f4f f4fVar, int i) {
        f4fVar.zzd |= 16;
        f4fVar.zzi = i;
    }

    public static /* synthetic */ void p(f4f f4fVar, long j) {
        f4fVar.zzd |= 4;
        f4fVar.zzg = j;
    }

    public static /* synthetic */ void q(f4f f4fVar) {
        f4fVar.zzd |= 2;
        f4fVar.zzf = true;
    }

    public static x3f r() {
        return (x3f) zzb.f();
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new f4f();
        }
        if (i2 == 4) {
            return new x3f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
