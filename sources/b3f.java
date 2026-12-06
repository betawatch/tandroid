// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b3f extends ffe {
    private static final b3f zzb;
    private int zzd;
    private hwe zze;
    private long zzf;

    static {
        b3f b3fVar = new b3f();
        zzb = b3fVar;
        ffe.k(b3f.class, b3fVar);
    }

    public static /* synthetic */ void n(b3f b3fVar, hwe hweVar) {
        b3fVar.zze = hweVar;
        b3fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(b3f b3fVar, long j) {
        b3fVar.zzd |= 2;
        b3fVar.zzf = j;
    }

    public static q2f p() {
        return (q2f) zzb.f();
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new b3f();
        }
        if (i2 == 4) {
            return new q2f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
