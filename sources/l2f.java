// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class l2f extends lde {
    private static final l2f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        l2f l2fVar = new l2f();
        zzb = l2fVar;
        lde.k(l2f.class, l2fVar);
    }

    public static /* synthetic */ void n(l2f l2fVar, boolean z) {
        l2fVar.zzd |= 8;
        l2fVar.zzh = z;
    }

    public static /* synthetic */ void o(l2f l2fVar, int i) {
        l2fVar.zzd |= 16;
        l2fVar.zzi = i;
    }

    public static /* synthetic */ void p(l2f l2fVar, long j) {
        l2fVar.zzd |= 4;
        l2fVar.zzg = j;
    }

    public static /* synthetic */ void q(l2f l2fVar) {
        l2fVar.zzd |= 2;
        l2fVar.zzf = true;
    }

    public static d2f r() {
        return (d2f) zzb.f();
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new l2f();
        }
        if (i2 == 4) {
            return new d2f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
