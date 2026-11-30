// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mef extends imf {
    private static final mef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private lmf zzg;
    private lmf zzh;
    private qmf zzi;
    private qmf zzj;
    private int zzk;

    static {
        mef mefVar = new mef();
        zzb = mefVar;
        imf.e(mef.class, mefVar);
    }

    public mef() {
        jmf jmfVar = jmf.d;
        this.zzg = jmfVar;
        this.zzh = jmfVar;
        eof eofVar = eof.d;
        this.zzi = eofVar;
        this.zzj = eofVar;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", w9f.s, "zzg", "zzh", "zzi", "zzj", "zzk", zj2.r});
        }
        if (i2 == 3) {
            return new mef();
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
