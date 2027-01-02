// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fhi extends tri {
    private static final fhi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        fhi fhiVar = new fhi();
        zzb = fhiVar;
        tri.e(fhi.class, fhiVar);
    }

    public static dhi l() {
        return (dhi) zzb.j();
    }

    public static /* synthetic */ void m(fhi fhiVar, int i) {
        fhiVar.zzd |= 2;
        fhiVar.zzf = i;
    }

    public static /* synthetic */ void n(fhi fhiVar, int i) {
        fhiVar.zzd |= 4;
        fhiVar.zzg = i;
    }

    public static /* synthetic */ void o(fhi fhiVar, int i) {
        fhiVar.zzd |= 8;
        fhiVar.zzh = i;
    }

    public static /* synthetic */ void p(fhi fhiVar, int i) {
        fhiVar.zzd |= 16;
        fhiVar.zzi = i;
    }

    public static /* synthetic */ void q(fhi fhiVar, int i) {
        fhiVar.zze = i - 1;
        fhiVar.zzd |= 1;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", fh5.x, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new fhi();
        }
        if (i2 == 4) {
            return new dhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
