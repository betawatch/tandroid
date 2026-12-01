// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lef extends cpf {
    private static final lef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        lef lefVar = new lef();
        zzb = lefVar;
        cpf.e(lef.class, lefVar);
    }

    public static jef l() {
        return (jef) zzb.j();
    }

    public static /* synthetic */ void m(lef lefVar, int i) {
        lefVar.zzd |= 2;
        lefVar.zzf = i;
    }

    public static /* synthetic */ void n(lef lefVar, int i) {
        lefVar.zzd |= 4;
        lefVar.zzg = i;
    }

    public static /* synthetic */ void o(lef lefVar, int i) {
        lefVar.zzd |= 8;
        lefVar.zzh = i;
    }

    public static /* synthetic */ void p(lef lefVar, int i) {
        lefVar.zzd |= 16;
        lefVar.zzi = i;
    }

    public static /* synthetic */ void q(lef lefVar, int i) {
        lefVar.zze = i - 1;
        lefVar.zzd |= 1;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", jpf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new lef();
        }
        if (i2 == 4) {
            return new jef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
