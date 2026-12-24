// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d1g extends h7g {
    private static final d1g zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        d1g d1gVar = new d1g();
        zzb = d1gVar;
        h7g.e(d1g.class, d1gVar);
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            cyf cyfVar = cyf.w;
            return new e9g(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", cyfVar, "zzj", cyfVar, "zzk"});
        }
        if (i2 == 3) {
            return new d1g();
        }
        if (i2 == 4) {
            return new j1f(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
