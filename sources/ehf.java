// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ehf extends imf {
    private static final ehf zzb;
    private int zzd;
    private qmf zze;
    private qmf zzf;
    private thf zzg;

    static {
        ehf ehfVar = new ehf();
        zzb = ehfVar;
        imf.e(ehf.class, ehfVar);
    }

    public ehf() {
        eof eofVar = eof.d;
        this.zze = eofVar;
        this.zzf = eofVar;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", cif.class, "zzf", qdf.class, "zzg"});
        }
        if (i2 == 3) {
            return new ehf();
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
