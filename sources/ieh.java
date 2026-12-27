// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ieh extends zoh {
    private static final ieh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ieh iehVar = new ieh();
        zzb = iehVar;
        zoh.e(ieh.class, iehVar);
    }

    public static geh l() {
        return (geh) zzb.j();
    }

    public static /* synthetic */ void m(ieh iehVar, int i) {
        iehVar.zzd |= 2;
        iehVar.zzf = i;
    }

    public static /* synthetic */ void n(ieh iehVar, int i) {
        iehVar.zzd |= 4;
        iehVar.zzg = i;
    }

    public static /* synthetic */ void o(ieh iehVar, int i) {
        iehVar.zzd |= 8;
        iehVar.zzh = i;
    }

    public static /* synthetic */ void p(ieh iehVar, int i) {
        iehVar.zzd |= 16;
        iehVar.zzi = i;
    }

    public static /* synthetic */ void q(ieh iehVar, int i) {
        iehVar.zze = i - 1;
        iehVar.zzd |= 1;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", qr5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ieh();
        }
        if (i2 == 4) {
            return new geh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
