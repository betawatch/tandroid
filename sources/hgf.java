// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hgf extends xrf {
    private static final hgf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private fsf zzi;
    private fsf zzj;
    private String zzk;

    static {
        hgf hgfVar = new hgf();
        zzb = hgfVar;
        xrf.e(hgf.class, hgfVar);
    }

    public hgf() {
        ttf ttfVar = ttf.d;
        this.zzi = ttfVar;
        this.zzj = ttfVar;
        this.zzk = "";
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", ol7.h, "zzf", "zzg", ll2.r, "zzh", "zzi", amf.class, "zzj", amf.class, "zzk"});
        }
        if (i2 == 3) {
            return new hgf();
        }
        if (i2 == 4) {
            return new xle(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
