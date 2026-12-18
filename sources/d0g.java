// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d0g extends v4g {
    private static final d0g zzb;
    private int zzd;
    private String zze = "";
    private d5g zzf;
    private d5g zzg;
    private boolean zzh;

    static {
        d0g d0gVar = new d0g();
        zzb = d0gVar;
        v4g.e(d0g.class, d0gVar);
    }

    public d0g() {
        r6g r6gVar = r6g.d;
        this.zzf = r6gVar;
        this.zzg = r6gVar;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", exf.class, "zzg", hwf.class, "zzh"});
        }
        if (i2 == 3) {
            return new d0g();
        }
        if (i2 == 4) {
            return new vyf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
