// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v3f extends yfe {
    private static final v3f zzb;
    private int zzd;
    private axe zze;
    private long zzf;

    static {
        v3f v3fVar = new v3f();
        zzb = v3fVar;
        yfe.k(v3f.class, v3fVar);
    }

    public static /* synthetic */ void n(v3f v3fVar, axe axeVar) {
        v3fVar.zze = axeVar;
        v3fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(v3f v3fVar, long j) {
        v3fVar.zzd |= 2;
        v3fVar.zzf = j;
    }

    public static k3f p() {
        return (k3f) zzb.f();
    }

    @Override // yfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qoe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new v3f();
        }
        if (i2 == 4) {
            return new k3f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
