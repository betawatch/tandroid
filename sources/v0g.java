// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v0g extends v4g {
    private static final v0g zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private d5g zzg;
    private d5g zzh;
    private int zzi;

    static {
        v0g v0gVar = new v0g();
        zzb = v0gVar;
        v4g.e(v0g.class, v0gVar);
    }

    public v0g() {
        r6g r6gVar = r6g.d;
        this.zzg = r6gVar;
        this.zzh = r6gVar;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", bt7.x, "zzf", ewe.x, "zzg", hwf.class, "zzh", hwf.class, "zzi", bt7.n});
        }
        if (i2 == 3) {
            return new v0g();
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
