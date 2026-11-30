// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nff extends aof {
    private static final nff zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        nff nffVar = new nff();
        zzb = nffVar;
        aof.e(nff.class, nffVar);
    }

    public static lff l() {
        return (lff) zzb.j();
    }

    public static /* synthetic */ void m(nff nffVar, String str) {
        str.getClass();
        nffVar.zzd |= 1;
        nffVar.zze = str;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new nff();
        }
        if (i2 == 4) {
            return new lff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
