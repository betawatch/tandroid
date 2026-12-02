// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hhf extends dpf {
    private static final hhf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private gpf zzg;
    private gpf zzh;
    private lpf zzi;
    private lpf zzj;
    private int zzk;

    static {
        hhf hhfVar = new hhf();
        zzb = hhfVar;
        dpf.e(hhf.class, hhfVar);
    }

    public hhf() {
        epf epfVar = epf.d;
        this.zzg = epfVar;
        this.zzh = epfVar;
        zqf zqfVar = zqf.d;
        this.zzi = zqfVar;
        this.zzj = zqfVar;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", rcf.s, "zzg", "zzh", "zzi", "zzj", "zzk", tk2.r});
        }
        if (i2 == 3) {
            return new hhf();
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
