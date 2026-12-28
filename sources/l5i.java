// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l5i extends vgi {
    private static final l5i zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        l5i l5iVar = new l5i();
        zzb = l5iVar;
        vgi.e(l5i.class, l5iVar);
    }

    public static i5i l() {
        return (i5i) zzb.j();
    }

    public static /* synthetic */ void m(l5i l5iVar, String str) {
        str.getClass();
        l5iVar.zzd |= 1;
        l5iVar.zze = str;
    }

    public static /* synthetic */ void n(l5i l5iVar, String str) {
        str.getClass();
        l5iVar.zzd |= 2;
        l5iVar.zzf = str;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new l5i();
        }
        if (i2 == 4) {
            return new i5i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
