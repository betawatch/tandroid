// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fwe extends dae {
    private static final fwe zzb;
    private int zzd;
    private bbe zze = pie.e;
    private String zzf = "";
    private boolean zzg;

    static {
        fwe fweVar = new fwe();
        zzb = fweVar;
        dae.k(fwe.class, fweVar);
    }

    public static /* synthetic */ void n(fwe fweVar, boolean z) {
        fweVar.zzd |= 2;
        fweVar.zzg = z;
    }

    public static fwe o() {
        return zzb;
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", vve.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new fwe();
        }
        if (i2 == 4) {
            return new fve(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
