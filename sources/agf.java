// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class agf extends dse {
    private static final agf zzb;
    private int zzd;
    private g9f zze;
    private long zzf;

    static {
        agf agfVar = new agf();
        zzb = agfVar;
        dse.k(agf.class, agfVar);
    }

    public static /* synthetic */ void n(agf agfVar, g9f g9fVar) {
        agfVar.zze = g9fVar;
        agfVar.zzd |= 1;
    }

    public static /* synthetic */ void o(agf agfVar, long j) {
        agfVar.zzd |= 2;
        agfVar.zzf = j;
    }

    public static pff p() {
        return (pff) zzb.f();
    }

    @Override // dse
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v0f(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new agf();
        }
        if (i2 == 4) {
            return new pff(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
