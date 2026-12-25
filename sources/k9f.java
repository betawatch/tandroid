// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k9f extends jte {
    private static final k9f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        k9f k9fVar = new k9f();
        zzb = k9fVar;
        jte.k(k9f.class, k9fVar);
    }

    public static void o(k9f k9fVar, ibf ibfVar) {
        k9fVar.zzh = ibfVar.a;
        k9fVar.zzd |= 2;
    }

    public static /* synthetic */ void p(k9f k9fVar, kff kffVar) {
        k9fVar.zzf = kffVar;
        k9fVar.zze = 4;
    }

    public static /* synthetic */ void q(k9f k9fVar, iif iifVar) {
        k9fVar.zzf = iifVar;
        k9fVar.zze = 3;
    }

    public static /* synthetic */ void r(k9f k9fVar, int i) {
        k9fVar.zzg = i - 1;
        k9fVar.zzd |= 1;
    }

    public static s8f s() {
        return (s8f) zzb.f();
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", fie.c, qdf.class, iif.class, kff.class, "zzh", fie.e});
        }
        if (i2 == 3) {
            return new k9f();
        }
        if (i2 == 4) {
            return new s8f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final kff n() {
        return this.zze == 4 ? (kff) this.zzf : kff.o();
    }
}
