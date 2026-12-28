// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g6i extends vgi {
    private static final g6i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        g6i g6iVar = new g6i();
        zzb = g6iVar;
        vgi.e(g6i.class, g6iVar);
    }

    public static e6i l() {
        return (e6i) zzb.j();
    }

    public static /* synthetic */ void m(g6i g6iVar, int i) {
        g6iVar.zzd |= 2;
        g6iVar.zzf = i;
    }

    public static /* synthetic */ void n(g6i g6iVar, int i) {
        g6iVar.zzd |= 4;
        g6iVar.zzg = i;
    }

    public static /* synthetic */ void o(g6i g6iVar, int i) {
        g6iVar.zzd |= 8;
        g6iVar.zzh = i;
    }

    public static /* synthetic */ void p(g6i g6iVar, int i) {
        g6iVar.zzd |= 16;
        g6iVar.zzi = i;
    }

    public static /* synthetic */ void q(g6i g6iVar, int i) {
        g6iVar.zze = i - 1;
        g6iVar.zzd |= 1;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", dm5.x, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new g6i();
        }
        if (i2 == 4) {
            return new e6i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
