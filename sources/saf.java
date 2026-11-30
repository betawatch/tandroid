// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class saf extends imf {
    private static final saf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private qmf zzi;
    private qmf zzj;
    private String zzk;

    static {
        saf safVar = new saf();
        zzb = safVar;
        imf.e(saf.class, safVar);
    }

    public saf() {
        eof eofVar = eof.d;
        this.zzi = eofVar;
        this.zzj = eofVar;
        this.zzk = "";
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", zh7.h, "zzf", "zzg", zj2.r, "zzh", "zzi", lgf.class, "zzj", lgf.class, "zzk"});
        }
        if (i2 == 3) {
            return new saf();
        }
        if (i2 == 4) {
            return new ige(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
