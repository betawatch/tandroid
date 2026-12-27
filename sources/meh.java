// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class meh extends zoh {
    private static final meh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        meh mehVar = new meh();
        zzb = mehVar;
        zoh.e(meh.class, mehVar);
    }

    public static keh l() {
        return (keh) zzb.j();
    }

    public static /* synthetic */ void m(meh mehVar, int i) {
        mehVar.zzd |= 2;
        mehVar.zzf = i;
    }

    public static /* synthetic */ void n(meh mehVar, int i) {
        mehVar.zzd |= 4;
        mehVar.zzg = i;
    }

    public static /* synthetic */ void o(meh mehVar, boolean z) {
        mehVar.zzd |= 8;
        mehVar.zzh = z;
    }

    public static /* synthetic */ void p(meh mehVar, int i) {
        mehVar.zze = i - 1;
        mehVar.zzd |= 1;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", vt7.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new meh();
        }
        if (i2 == 4) {
            return new keh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
