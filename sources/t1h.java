// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t1h extends ydg {
    private static final t1h zzb;
    private int zzd;
    private zug zze;
    private long zzf;

    static {
        t1h t1hVar = new t1h();
        zzb = t1hVar;
        ydg.k(t1h.class, t1hVar);
    }

    public static /* synthetic */ void n(t1h t1hVar, zug zugVar) {
        t1hVar.zze = zugVar;
        t1hVar.zzd |= 1;
    }

    public static /* synthetic */ void o(t1h t1hVar, long j) {
        t1hVar.zzd |= 2;
        t1hVar.zzf = j;
    }

    public static i1h p() {
        return (i1h) zzb.f();
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new t1h();
        }
        if (i2 == 4) {
            return new i1h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
