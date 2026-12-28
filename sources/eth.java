// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eth extends g4h {
    private static final eth zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        eth ethVar = new eth();
        zzb = ethVar;
        g4h.k(eth.class, ethVar);
    }

    public static /* synthetic */ void n(eth ethVar, boolean z) {
        ethVar.zzd |= 8;
        ethVar.zzh = z;
    }

    public static /* synthetic */ void o(eth ethVar) {
        ethVar.zzd |= 16;
        ethVar.zzi = 0;
    }

    public static /* synthetic */ void p(eth ethVar, long j) {
        ethVar.zzd |= 4;
        ethVar.zzg = j;
    }

    public static /* synthetic */ void q(eth ethVar) {
        ethVar.zzd |= 2;
        ethVar.zzf = true;
    }

    public static wsh r() {
        return (wsh) zzb.f();
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new eth();
        }
        if (i2 == 4) {
            return new wsh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
