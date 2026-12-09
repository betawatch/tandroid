// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class awe extends yfe {
    private static final awe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        awe aweVar = new awe();
        zzb = aweVar;
        yfe.k(awe.class, aweVar);
    }

    public static void o(awe aweVar, yxe yxeVar) {
        aweVar.zzh = yxeVar.a;
        aweVar.zzd |= 2;
    }

    public static /* synthetic */ void p(awe aweVar, b2f b2fVar) {
        aweVar.zzf = b2fVar;
        aweVar.zze = 4;
    }

    public static /* synthetic */ void q(awe aweVar, z4f z4fVar) {
        aweVar.zzf = z4fVar;
        aweVar.zze = 3;
    }

    public static /* synthetic */ void r(awe aweVar, int i) {
        aweVar.zzg = i - 1;
        aweVar.zzd |= 1;
    }

    public static ive s() {
        return (ive) zzb.f();
    }

    @Override // yfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qoe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", u4e.c, h0f.class, z4f.class, b2f.class, "zzh", u4e.e});
        }
        if (i2 == 3) {
            return new awe();
        }
        if (i2 == 4) {
            return new ive(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final b2f n() {
        return this.zze == 4 ? (b2f) this.zzf : b2f.o();
    }
}
