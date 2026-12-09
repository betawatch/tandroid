// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jmf extends qsf {
    private static final jmf zzb;
    private int zzd;
    private long zze;
    private wsf zzf;
    private wsf zzg;

    static {
        jmf jmfVar = new jmf();
        zzb = jmfVar;
        qsf.e(jmf.class, jmfVar);
    }

    public jmf() {
        utf utfVar = utf.d;
        this.zzf = utfVar;
        this.zzg = utfVar;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new jmf();
        }
        if (i2 == 4) {
            return new qme(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
