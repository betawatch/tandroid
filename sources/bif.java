// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bif extends dpf {
    private static final bif zzb;
    private int zzd;
    private lpf zze = zqf.d;
    private boolean zzf;
    private boolean zzg;
    private long zzh;
    private long zzi;
    private long zzj;

    static {
        bif bifVar = new bif();
        zzb = bifVar;
        dpf.e(bif.class, bifVar);
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u0006ဂ\u0004", new Object[]{"zzd", "zze", ehf.class, "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new bif();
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
