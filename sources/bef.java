// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class bef extends dpf {
    private static final bef zzb;
    private int zzd;
    private int zze;

    static {
        bef befVar = new bef();
        zzb = befVar;
        dpf.e(bef.class, befVar);
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", kpf.r});
        }
        if (i2 == 3) {
            return new bef();
        }
        if (i2 == 4) {
            return new eje(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
