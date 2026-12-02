// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ikf extends dpf {
    private static final ikf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private lpf zzg = zqf.d;

    static {
        ikf ikfVar = new ikf();
        zzb = ikfVar;
        dpf.e(ikf.class, ikfVar);
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", lkf.class});
        }
        if (i2 == 3) {
            return new ikf();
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
