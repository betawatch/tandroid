// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class b0f extends lde {
    private static final b0f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private twe zzg;
    private fxe zzh;

    static {
        b0f b0fVar = new b0f();
        zzb = b0fVar;
        lde.k(b0f.class, b0fVar);
    }

    public static /* synthetic */ void n(b0f b0fVar, nse nseVar) {
        b0fVar.zzf = nseVar;
        b0fVar.zze = 2;
    }

    public static /* synthetic */ void o(b0f b0fVar, nte nteVar) {
        b0fVar.zzf = nteVar;
        b0fVar.zze = 3;
    }

    public static /* synthetic */ void p(b0f b0fVar, dve dveVar) {
        dveVar.getClass();
        b0fVar.zzf = dveVar;
        b0fVar.zze = 7;
    }

    public static /* synthetic */ void q(b0f b0fVar, twe tweVar) {
        tweVar.getClass();
        b0fVar.zzg = tweVar;
        b0fVar.zzd |= 1;
    }

    public static /* synthetic */ void r(b0f b0fVar, h1f h1fVar) {
        b0fVar.zzf = h1fVar;
        b0fVar.zze = 8;
    }

    public static /* synthetic */ void s(b0f b0fVar, w1f w1fVar) {
        b0fVar.zzf = w1fVar;
        b0fVar.zze = 4;
    }

    public static tze t() {
        return (tze) zzb.f();
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", nse.class, nte.class, w1f.class, dwe.class, "zzh", dve.class, h1f.class});
        }
        if (i2 == 3) {
            return new b0f();
        }
        if (i2 == 4) {
            return new tze(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
