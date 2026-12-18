// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rzf extends v4g {
    private static final rzf zzb;
    private int zzd;
    private d5g zze;
    private d5g zzf;
    private g0g zzg;

    static {
        rzf rzfVar = new rzf();
        zzb = rzfVar;
        v4g.e(rzf.class, rzfVar);
    }

    public rzf() {
        r6g r6gVar = r6g.d;
        this.zze = r6gVar;
        this.zzf = r6gVar;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", p0g.class, "zzf", cwf.class, "zzg"});
        }
        if (i2 == 3) {
            return new rzf();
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
