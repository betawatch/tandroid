// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class oye extends lce {
    private static final oye zzb;
    private int zzd;
    private jde zze = xke.e;
    private String zzf = "";
    private boolean zzg;

    static {
        oye oyeVar = new oye();
        zzb = oyeVar;
        lce.k(oye.class, oyeVar);
    }

    public static /* synthetic */ void n(oye oyeVar, boolean z) {
        oyeVar.zzd |= 2;
        oyeVar.zzg = z;
    }

    public static oye o() {
        return zzb;
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", eye.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new oye();
        }
        if (i2 == 4) {
            return new oxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
