// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class twe extends dae {
    private static final twe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private lte zzg;
    private xte zzh;

    static {
        twe tweVar = new twe();
        zzb = tweVar;
        dae.k(twe.class, tweVar);
    }

    public static /* synthetic */ void n(twe tweVar, fpe fpeVar) {
        tweVar.zzf = fpeVar;
        tweVar.zze = 2;
    }

    public static /* synthetic */ void o(twe tweVar, fqe fqeVar) {
        tweVar.zzf = fqeVar;
        tweVar.zze = 3;
    }

    public static /* synthetic */ void p(twe tweVar, vre vreVar) {
        vreVar.getClass();
        tweVar.zzf = vreVar;
        tweVar.zze = 7;
    }

    public static /* synthetic */ void q(twe tweVar, lte lteVar) {
        lteVar.getClass();
        tweVar.zzg = lteVar;
        tweVar.zzd |= 1;
    }

    public static /* synthetic */ void r(twe tweVar, zxe zxeVar) {
        tweVar.zzf = zxeVar;
        tweVar.zze = 8;
    }

    public static /* synthetic */ void s(twe tweVar, oye oyeVar) {
        tweVar.zzf = oyeVar;
        tweVar.zze = 4;
    }

    public static kwe t() {
        return (kwe) zzb.f();
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", fpe.class, fqe.class, oye.class, vse.class, "zzh", vre.class, zxe.class});
        }
        if (i2 == 3) {
            return new twe();
        }
        if (i2 == 4) {
            return new kwe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
