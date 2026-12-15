// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kjf extends buf {
    private static final kjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        kjf kjfVar = new kjf();
        zzb = kjfVar;
        buf.e(kjf.class, kjfVar);
    }

    public static ijf l() {
        return (ijf) zzb.j();
    }

    public static /* synthetic */ void m(kjf kjfVar, int i) {
        kjfVar.zzd |= 2;
        kjfVar.zzf = i;
    }

    public static /* synthetic */ void n(kjf kjfVar, int i) {
        kjfVar.zzd |= 4;
        kjfVar.zzg = i;
    }

    public static /* synthetic */ void o(kjf kjfVar, int i) {
        kjfVar.zzd |= 8;
        kjfVar.zzh = i;
    }

    public static /* synthetic */ void p(kjf kjfVar, int i) {
        kjfVar.zzd |= 16;
        kjfVar.zzi = i;
    }

    public static /* synthetic */ void q(kjf kjfVar, int i) {
        kjfVar.zze = i - 1;
        kjfVar.zzd |= 1;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", iuf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new kjf();
        }
        if (i2 == 4) {
            return new ijf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
