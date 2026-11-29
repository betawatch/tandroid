// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dcf extends umf {
    private static final dcf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        dcf dcfVar = new dcf();
        zzb = dcfVar;
        umf.e(dcf.class, dcfVar);
    }

    public static bcf l() {
        return (bcf) zzb.j();
    }

    public static /* synthetic */ void m(dcf dcfVar, int i) {
        dcfVar.zzd |= 2;
        dcfVar.zzf = i;
    }

    public static /* synthetic */ void n(dcf dcfVar, int i) {
        dcfVar.zzd |= 4;
        dcfVar.zzg = i;
    }

    public static /* synthetic */ void o(dcf dcfVar, int i) {
        dcfVar.zzd |= 8;
        dcfVar.zzh = i;
    }

    public static /* synthetic */ void p(dcf dcfVar, int i) {
        dcfVar.zzd |= 16;
        dcfVar.zzi = i;
    }

    public static /* synthetic */ void q(dcf dcfVar, int i) {
        dcfVar.zze = i - 1;
        dcfVar.zzd |= 1;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", bnf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new dcf();
        }
        if (i2 == 4) {
            return new bcf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
