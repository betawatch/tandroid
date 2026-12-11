// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m3f extends rfe {
    private static final m3f zzb;
    private int zzd;
    private swe zze;
    private long zzf;

    static {
        m3f m3fVar = new m3f();
        zzb = m3fVar;
        rfe.k(m3f.class, m3fVar);
    }

    public static /* synthetic */ void n(m3f m3fVar, swe sweVar) {
        m3fVar.zze = sweVar;
        m3fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(m3f m3fVar, long j) {
        m3fVar.zzd |= 2;
        m3fVar.zzf = j;
    }

    public static b3f p() {
        return (b3f) zzb.f();
    }

    @Override // rfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ioe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new m3f();
        }
        if (i2 == 4) {
            return new b3f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
