// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e0h extends jcg {
    private static final e0h zzb;
    private int zzd;
    private ktg zze;
    private long zzf;

    static {
        e0h e0hVar = new e0h();
        zzb = e0hVar;
        jcg.k(e0h.class, e0hVar);
    }

    public static /* synthetic */ void n(e0h e0hVar, ktg ktgVar) {
        e0hVar.zze = ktgVar;
        e0hVar.zzd |= 1;
    }

    public static /* synthetic */ void o(e0h e0hVar, long j) {
        e0hVar.zzd |= 2;
        e0hVar.zzf = j;
    }

    public static tzg p() {
        return (tzg) zzb.f();
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new e0h();
        }
        if (i2 == 4) {
            return new tzg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
