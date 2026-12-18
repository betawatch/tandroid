// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a0g extends v4g {
    private static final a0g zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private d5g zzg = r6g.d;

    static {
        a0g a0gVar = new a0g();
        zzb = a0gVar;
        v4g.e(a0g.class, a0gVar);
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", d0g.class});
        }
        if (i2 == 3) {
            return new a0g();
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
