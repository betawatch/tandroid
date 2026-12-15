// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kpf extends puf {
    private static final kpf zzb;
    private int zzd;
    private xuf zze;
    private xuf zzf;
    private zpf zzg;

    static {
        kpf kpfVar = new kpf();
        zzb = kpfVar;
        puf.e(kpf.class, kpfVar);
    }

    public kpf() {
        lwf lwfVar = lwf.d;
        this.zze = lwfVar;
        this.zzf = lwfVar;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", iqf.class, "zzf", wlf.class, "zzg"});
        }
        if (i2 == 3) {
            return new kpf();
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
