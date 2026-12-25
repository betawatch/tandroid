// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kff extends jte {
    private static final kff zzb;
    private int zzd;
    private hue zze = u1f.e;
    private String zzf = "";
    private boolean zzg;

    static {
        kff kffVar = new kff();
        zzb = kffVar;
        jte.k(kff.class, kffVar);
    }

    public static /* synthetic */ void n(kff kffVar, boolean z) {
        kffVar.zzd |= 2;
        kffVar.zzg = z;
    }

    public static kff o() {
        return zzb;
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", aff.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new kff();
        }
        if (i2 == 4) {
            return new kef(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
