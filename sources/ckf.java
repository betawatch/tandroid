// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ckf extends dpf {
    private static final ckf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ckf ckfVar = new ckf();
        zzb = ckfVar;
        dpf.e(ckf.class, ckfVar);
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            pi5 pi5Var = pi5.w;
            return new arf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", pi5Var, "zzf", pi5Var});
        }
        if (i2 == 3) {
            return new ckf();
        }
        if (i2 == 4) {
            return new ejf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
