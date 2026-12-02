// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mef extends dpf {
    private static final mef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        mef mefVar = new mef();
        zzb = mefVar;
        dpf.e(mef.class, mefVar);
    }

    public static kef l() {
        return (kef) zzb.j();
    }

    public static /* synthetic */ void m(mef mefVar, int i) {
        mefVar.zzd |= 2;
        mefVar.zzf = i;
    }

    public static /* synthetic */ void n(mef mefVar, int i) {
        mefVar.zzd |= 4;
        mefVar.zzg = i;
    }

    public static /* synthetic */ void o(mef mefVar, int i) {
        mefVar.zzd |= 8;
        mefVar.zzh = i;
    }

    public static /* synthetic */ void p(mef mefVar, int i) {
        mefVar.zzd |= 16;
        mefVar.zzi = i;
    }

    public static /* synthetic */ void q(mef mefVar, int i) {
        mefVar.zze = i - 1;
        mefVar.zzd |= 1;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", kpf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new mef();
        }
        if (i2 == 4) {
            return new kef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
