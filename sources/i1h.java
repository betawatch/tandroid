// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i1h extends jcg {
    private static final i1h zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        i1h i1hVar = new i1h();
        zzb = i1hVar;
        jcg.k(i1h.class, i1hVar);
    }

    public static /* synthetic */ void n(i1h i1hVar, boolean z) {
        i1hVar.zzd |= 8;
        i1hVar.zzh = z;
    }

    public static /* synthetic */ void o(i1h i1hVar) {
        i1hVar.zzd |= 16;
        i1hVar.zzi = 0;
    }

    public static /* synthetic */ void p(i1h i1hVar, long j) {
        i1hVar.zzd |= 4;
        i1hVar.zzg = j;
    }

    public static /* synthetic */ void q(i1h i1hVar) {
        i1hVar.zzd |= 2;
        i1hVar.zzf = true;
    }

    public static a1h r() {
        return (a1h) zzb.f();
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new i1h();
        }
        if (i2 == 4) {
            return new a1h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
