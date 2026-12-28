// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j6i extends vgi {
    private static final j6i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        j6i j6iVar = new j6i();
        zzb = j6iVar;
        vgi.e(j6i.class, j6iVar);
    }

    public static i6i l() {
        return (i6i) zzb.j();
    }

    public static /* synthetic */ void m(j6i j6iVar, int i) {
        j6iVar.zzd |= 2;
        j6iVar.zzf = i;
    }

    public static /* synthetic */ void n(j6i j6iVar, int i) {
        j6iVar.zzd |= 4;
        j6iVar.zzg = i;
    }

    public static /* synthetic */ void o(j6i j6iVar, boolean z) {
        j6iVar.zzd |= 8;
        j6iVar.zzh = z;
    }

    public static /* synthetic */ void p(j6i j6iVar, int i) {
        j6iVar.zze = i - 1;
        j6iVar.zzd |= 1;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", gn7.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new j6i();
        }
        if (i2 == 4) {
            return new i6i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
