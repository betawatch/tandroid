// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ndf extends dpf {
    private static final ndf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private lpf zzi;
    private lpf zzj;
    private String zzk;

    static {
        ndf ndfVar = new ndf();
        zzb = ndfVar;
        dpf.e(ndf.class, ndfVar);
    }

    public ndf() {
        zqf zqfVar = zqf.d;
        this.zzi = zqfVar;
        this.zzj = zqfVar;
        this.zzk = "";
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", dk7.h, "zzf", "zzg", tk2.r, "zzh", "zzi", gjf.class, "zzj", gjf.class, "zzk"});
        }
        if (i2 == 3) {
            return new ndf();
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
