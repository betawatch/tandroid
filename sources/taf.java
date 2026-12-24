// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class taf extends sue {
    private static final taf zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        taf tafVar = new taf();
        zzb = tafVar;
        sue.k(taf.class, tafVar);
    }

    public static void o(taf tafVar, rcf rcfVar) {
        tafVar.zzh = rcfVar.a;
        tafVar.zzd |= 2;
    }

    public static /* synthetic */ void p(taf tafVar, tgf tgfVar) {
        tafVar.zzf = tgfVar;
        tafVar.zze = 4;
    }

    public static /* synthetic */ void q(taf tafVar, rjf rjfVar) {
        tafVar.zzf = rjfVar;
        tafVar.zze = 3;
    }

    public static /* synthetic */ void r(taf tafVar, int i) {
        tafVar.zzg = i - 1;
        tafVar.zzd |= 1;
    }

    public static baf s() {
        return (baf) zzb.f();
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", oje.c, zef.class, rjf.class, tgf.class, "zzh", oje.e});
        }
        if (i2 == 3) {
            return new taf();
        }
        if (i2 == 4) {
            return new baf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final tgf n() {
        return this.zze == 4 ? (tgf) this.zzf : tgf.o();
    }
}
