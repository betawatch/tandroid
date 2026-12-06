// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ghf extends xrf {
    private static final ghf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ghf ghfVar = new ghf();
        zzb = ghfVar;
        xrf.e(ghf.class, ghfVar);
    }

    public static fhf l() {
        return (fhf) zzb.j();
    }

    public static /* synthetic */ void m(ghf ghfVar, int i) {
        ghfVar.zzd |= 2;
        ghfVar.zzf = i;
    }

    public static /* synthetic */ void n(ghf ghfVar, int i) {
        ghfVar.zzd |= 4;
        ghfVar.zzg = i;
    }

    public static /* synthetic */ void o(ghf ghfVar, int i) {
        ghfVar.zzd |= 8;
        ghfVar.zzh = i;
    }

    public static /* synthetic */ void p(ghf ghfVar, int i) {
        ghfVar.zzd |= 16;
        ghfVar.zzi = i;
    }

    public static /* synthetic */ void q(ghf ghfVar, int i) {
        ghfVar.zze = i - 1;
        ghfVar.zzd |= 1;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", esf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ghf();
        }
        if (i2 == 4) {
            return new fhf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
