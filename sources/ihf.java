// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ihf extends sue {
    private static final ihf zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private zdf zzg;
    private lef zzh;

    static {
        ihf ihfVar = new ihf();
        zzb = ihfVar;
        sue.k(ihf.class, ihfVar);
    }

    public static /* synthetic */ void n(ihf ihfVar, t9f t9fVar) {
        ihfVar.zzf = t9fVar;
        ihfVar.zze = 2;
    }

    public static /* synthetic */ void o(ihf ihfVar, taf tafVar) {
        ihfVar.zzf = tafVar;
        ihfVar.zze = 3;
    }

    public static /* synthetic */ void p(ihf ihfVar, jcf jcfVar) {
        jcfVar.getClass();
        ihfVar.zzf = jcfVar;
        ihfVar.zze = 7;
    }

    public static /* synthetic */ void q(ihf ihfVar, zdf zdfVar) {
        zdfVar.getClass();
        ihfVar.zzg = zdfVar;
        ihfVar.zzd |= 1;
    }

    public static /* synthetic */ void r(ihf ihfVar, nif nifVar) {
        ihfVar.zzf = nifVar;
        ihfVar.zze = 8;
    }

    public static /* synthetic */ void s(ihf ihfVar, cjf cjfVar) {
        ihfVar.zzf = cjfVar;
        ihfVar.zze = 4;
    }

    public static zgf t() {
        return (zgf) zzb.f();
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", t9f.class, taf.class, cjf.class, jdf.class, "zzh", jcf.class, nif.class});
        }
        if (i2 == 3) {
            return new ihf();
        }
        if (i2 == 4) {
            return new zgf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
