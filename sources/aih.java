// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class aih extends oqh {
    private static final aih zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        aih aihVar = new aih();
        zzb = aihVar;
        oqh.e(aih.class, aihVar);
    }

    public static zhh l() {
        return (zhh) zzb.j();
    }

    public static /* synthetic */ void m(aih aihVar, String str) {
        str.getClass();
        aihVar.zzd |= 1;
        aihVar.zze = str;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new aih();
        }
        if (i2 == 4) {
            return new zhh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
