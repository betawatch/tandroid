// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qye extends jbe {
    private static final qye zzb;
    private int zzd;
    private int zzf;
    private hce zze = vje.e;
    private String zzg = "";

    static {
        qye qyeVar = new qye();
        zzb = qyeVar;
        jbe.k(qye.class, qyeVar);
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new qye();
        }
        if (i2 == 4) {
            return new kyd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
