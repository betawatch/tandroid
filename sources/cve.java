// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cve extends afe {
    private static final cve zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        cve cveVar = new cve();
        zzb = cveVar;
        afe.k(cve.class, cveVar);
    }

    public static void o(cve cveVar, bxe bxeVar) {
        cveVar.zzh = bxeVar.a;
        cveVar.zzd |= 2;
    }

    public static /* synthetic */ void p(cve cveVar, d1f d1fVar) {
        cveVar.zzf = d1fVar;
        cveVar.zze = 4;
    }

    public static /* synthetic */ void q(cve cveVar, b4f b4fVar) {
        cveVar.zzf = b4fVar;
        cveVar.zze = 3;
    }

    public static /* synthetic */ void r(cve cveVar, int i) {
        cveVar.zzg = i - 1;
        cveVar.zzd |= 1;
    }

    public static kue s() {
        return (kue) zzb.f();
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", w3e.c, jze.class, b4f.class, d1f.class, "zzh", w3e.e});
        }
        if (i2 == 3) {
            return new cve();
        }
        if (i2 == 4) {
            return new kue(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final d1f n() {
        return this.zze == 4 ? (d1f) this.zzf : d1f.o();
    }
}
