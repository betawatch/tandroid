// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iif extends imf {
    private static final iif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private qmf zzg;
    private qmf zzh;
    private int zzi;

    static {
        iif iifVar = new iif();
        zzb = iifVar;
        imf.e(iif.class, iifVar);
    }

    public iif() {
        eof eofVar = eof.d;
        this.zzg = eofVar;
        this.zzh = eofVar;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", zj2.y, "zzf", og5.y, "zzg", vdf.class, "zzh", vdf.class, "zzi", zj2.r});
        }
        if (i2 == 3) {
            return new iif();
        }
        if (i2 == 4) {
            return new jgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
