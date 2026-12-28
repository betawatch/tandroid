// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gkh extends g4h {
    private static final gkh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        gkh gkhVar = new gkh();
        zzb = gkhVar;
        g4h.k(gkh.class, gkhVar);
    }

    public static void o(gkh gkhVar, emh emhVar) {
        gkhVar.zzh = emhVar.a;
        gkhVar.zzd |= 2;
    }

    public static /* synthetic */ void p(gkh gkhVar, gqh gqhVar) {
        gkhVar.zzf = gqhVar;
        gkhVar.zze = 4;
    }

    public static /* synthetic */ void q(gkh gkhVar, eth ethVar) {
        gkhVar.zzf = ethVar;
        gkhVar.zze = 3;
    }

    public static /* synthetic */ void r(gkh gkhVar, int i) {
        gkhVar.zzg = i - 1;
        gkhVar.zzd |= 1;
    }

    public static ojh s() {
        return (ojh) zzb.f();
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", btg.c, moh.class, eth.class, gqh.class, "zzh", btg.e});
        }
        if (i2 == 3) {
            return new gkh();
        }
        if (i2 == 4) {
            return new ojh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final gqh n() {
        return this.zze == 4 ? (gqh) this.zzf : gqh.o();
    }
}
