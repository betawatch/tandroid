// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nze extends lde {
    private static final nze zzb;
    private int zzd;
    private jee zze = xle.e;
    private String zzf = "";
    private boolean zzg;

    static {
        nze nzeVar = new nze();
        zzb = nzeVar;
        lde.k(nze.class, nzeVar);
    }

    public static /* synthetic */ void n(nze nzeVar, boolean z) {
        nzeVar.zzd |= 2;
        nzeVar.zzg = z;
    }

    public static nze o() {
        return zzb;
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", dze.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new nze();
        }
        if (i2 == 4) {
            return new nye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
