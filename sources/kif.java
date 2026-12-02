// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class kif extends dpf {
    private static final kif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        kif kifVar = new kif();
        zzb = kifVar;
        dpf.e(kif.class, kifVar);
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", pi5.s, "zzf", "zzg", kpf.F});
        }
        if (i2 == 3) {
            return new kif();
        }
        if (i2 == 4) {
            return new eje(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = dpfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
