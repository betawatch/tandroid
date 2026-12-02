// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dgf extends dqf {
    private static final dgf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        dgf dgfVar = new dgf();
        zzb = dgfVar;
        dqf.e(dgf.class, dgfVar);
    }

    public static bgf l() {
        return (bgf) zzb.j();
    }

    public static /* synthetic */ void m(dgf dgfVar, int i) {
        dgfVar.zzd |= 2;
        dgfVar.zzf = i;
    }

    public static /* synthetic */ void n(dgf dgfVar, int i) {
        dgfVar.zze = i - 1;
        dgfVar.zzd |= 1;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", xgf.y, "zzf"});
        }
        if (i2 == 3) {
            return new dgf();
        }
        if (i2 == 4) {
            return new bgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
