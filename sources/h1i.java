// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h1i extends hfh {
    private static final h1i zzb;
    private int zzd;
    private fgh zze = snh.e;
    private String zzf = "";
    private boolean zzg;

    static {
        h1i h1iVar = new h1i();
        zzb = h1iVar;
        hfh.k(h1i.class, h1iVar);
    }

    public static /* synthetic */ void n(h1i h1iVar, boolean z) {
        h1iVar.zzd |= 2;
        h1iVar.zzg = z;
    }

    public static h1i o() {
        return zzb;
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", x0i.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new h1i();
        }
        if (i2 == 4) {
            return new h0i(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
