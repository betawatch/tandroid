// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oqf extends puf {
    private static final oqf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private xuf zzg;
    private xuf zzh;
    private int zzi;

    static {
        oqf oqfVar = new oqf();
        zzb = oqfVar;
        puf.e(oqf.class, oqfVar);
    }

    public oqf() {
        lwf lwfVar = lwf.d;
        this.zzg = lwfVar;
        this.zzh = lwfVar;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", bm2.y, "zzf", cm5.y, "zzg", bmf.class, "zzh", bmf.class, "zzi", bm2.r});
        }
        if (i2 == 3) {
            return new oqf();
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
