// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dze extends dae {
    private static final dze zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        dze dzeVar = new dze();
        zzb = dzeVar;
        dae.k(dze.class, dzeVar);
    }

    public static /* synthetic */ void n(dze dzeVar, boolean z) {
        dzeVar.zzd |= 8;
        dzeVar.zzh = z;
    }

    public static /* synthetic */ void o(dze dzeVar) {
        dzeVar.zzd |= 16;
        dzeVar.zzi = 0;
    }

    public static /* synthetic */ void p(dze dzeVar, long j) {
        dzeVar.zzd |= 4;
        dzeVar.zzg = j;
    }

    public static /* synthetic */ void q(dze dzeVar) {
        dzeVar.zzd |= 2;
        dzeVar.zzf = true;
    }

    public static vye r() {
        return (vye) zzb.f();
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new dze();
        }
        if (i2 == 4) {
            return new vye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
