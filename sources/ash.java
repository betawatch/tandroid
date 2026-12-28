// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ash extends g4h {
    private static final ash zzb;
    private int zzd;
    private glh zze;
    private long zzf;

    static {
        ash ashVar = new ash();
        zzb = ashVar;
        g4h.k(ash.class, ashVar);
    }

    public static /* synthetic */ void n(ash ashVar, glh glhVar) {
        ashVar.zze = glhVar;
        ashVar.zzd |= 1;
    }

    public static /* synthetic */ void o(ash ashVar, long j) {
        ashVar.zzd |= 2;
        ashVar.zzf = j;
    }

    public static prh p() {
        return (prh) zzb.f();
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ash();
        }
        if (i2 == 4) {
            return new prh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
