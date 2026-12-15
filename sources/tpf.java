// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tpf extends puf {
    private static final tpf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private xuf zzg = lwf.d;

    static {
        tpf tpfVar = new tpf();
        zzb = tpfVar;
        puf.e(tpf.class, tpfVar);
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", wpf.class});
        }
        if (i2 == 3) {
            return new tpf();
        }
        if (i2 == 4) {
            return new pof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
