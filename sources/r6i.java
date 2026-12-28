// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r6i extends vgi {
    private static final r6i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        r6i r6iVar = new r6i();
        zzb = r6iVar;
        vgi.e(r6i.class, r6iVar);
    }

    public static p6i l() {
        return (p6i) zzb.j();
    }

    public static /* synthetic */ void m(r6i r6iVar, int i) {
        r6iVar.zzd |= 2;
        r6iVar.zzf = i;
    }

    public static /* synthetic */ void n(r6i r6iVar, int i) {
        r6iVar.zzd |= 4;
        r6iVar.zzg = i;
    }

    public static /* synthetic */ void o(r6i r6iVar, int i) {
        r6iVar.zzd |= 8;
        r6iVar.zzh = i;
    }

    public static /* synthetic */ void p(r6i r6iVar, int i) {
        r6iVar.zze = i - 1;
        r6iVar.zzd |= 1;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", g8h.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new r6i();
        }
        if (i2 == 4) {
            return new p6i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
