// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class eve extends jbe {
    private static final eve zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        eve eveVar = new eve();
        zzb = eveVar;
        jbe.k(eve.class, eveVar);
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new eve();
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
