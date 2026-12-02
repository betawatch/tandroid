// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ose extends mce {
    private static final ose zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        ose oseVar = new ose();
        zzb = oseVar;
        mce.k(ose.class, oseVar);
    }

    public static void o(ose oseVar, nue nueVar) {
        oseVar.zzh = nueVar.a;
        oseVar.zzd |= 2;
    }

    public static /* synthetic */ void p(ose oseVar, pye pyeVar) {
        oseVar.zzf = pyeVar;
        oseVar.zze = 4;
    }

    public static /* synthetic */ void q(ose oseVar, n1f n1fVar) {
        oseVar.zzf = n1fVar;
        oseVar.zze = 3;
    }

    public static /* synthetic */ void r(ose oseVar, int i) {
        oseVar.zzg = i - 1;
        oseVar.zzd |= 1;
    }

    public static wre s() {
        return (wre) zzb.f();
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", h1e.c, vwe.class, n1f.class, pye.class, "zzh", h1e.e});
        }
        if (i2 == 3) {
            return new ose();
        }
        if (i2 == 4) {
            return new wre(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final pye n() {
        return this.zze == 4 ? (pye) this.zzf : pye.o();
    }
}
