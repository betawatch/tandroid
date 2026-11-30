// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mxe extends jbe {
    private static final mxe zzb;
    private int zzd;
    private hce zze = vje.e;
    private String zzf = "";
    private boolean zzg;

    static {
        mxe mxeVar = new mxe();
        zzb = mxeVar;
        jbe.k(mxe.class, mxeVar);
    }

    public static /* synthetic */ void n(mxe mxeVar, boolean z) {
        mxeVar.zzd |= 2;
        mxeVar.zzg = z;
    }

    public static mxe o() {
        return zzb;
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", cxe.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new mxe();
        }
        if (i2 == 4) {
            return new mwe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
