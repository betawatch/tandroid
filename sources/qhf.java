// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qhf extends imf {
    private static final qhf zzb;
    private int zzd;
    private String zze = "";
    private qmf zzf;
    private qmf zzg;
    private boolean zzh;

    static {
        qhf qhfVar = new qhf();
        zzb = qhfVar;
        imf.e(qhf.class, qhfVar);
    }

    public qhf() {
        eof eofVar = eof.d;
        this.zzf = eofVar;
        this.zzg = eofVar;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", sef.class, "zzg", vdf.class, "zzh"});
        }
        if (i2 == 3) {
            return new qhf();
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
