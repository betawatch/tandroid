// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o1i extends ofh {
    private static final o1i zzb;
    private int zzd;
    private mgh zze = ynh.e;
    private String zzf = "";
    private boolean zzg;

    static {
        o1i o1iVar = new o1i();
        zzb = o1iVar;
        ofh.k(o1i.class, o1iVar);
    }

    public static /* synthetic */ void n(o1i o1iVar, boolean z) {
        o1iVar.zzd |= 2;
        o1iVar.zzg = z;
    }

    public static o1i o() {
        return zzb;
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", e1i.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new o1i();
        }
        if (i2 == 4) {
            return new o0i(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
