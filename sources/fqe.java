// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fqe extends dae {
    private static final fqe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        fqe fqeVar = new fqe();
        zzb = fqeVar;
        dae.k(fqe.class, fqeVar);
    }

    public static void o(fqe fqeVar, dse dseVar) {
        fqeVar.zzh = dseVar.a;
        fqeVar.zzd |= 2;
    }

    public static /* synthetic */ void p(fqe fqeVar, fwe fweVar) {
        fqeVar.zzf = fweVar;
        fqeVar.zze = 4;
    }

    public static /* synthetic */ void q(fqe fqeVar, dze dzeVar) {
        fqeVar.zzf = dzeVar;
        fqeVar.zze = 3;
    }

    public static /* synthetic */ void r(fqe fqeVar, int i) {
        fqeVar.zzg = i - 1;
        fqeVar.zzd |= 1;
    }

    public static npe s() {
        return (npe) zzb.f();
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", yyd.c, lue.class, dze.class, fwe.class, "zzh", yyd.e});
        }
        if (i2 == 3) {
            return new fqe();
        }
        if (i2 == 4) {
            return new npe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final fwe n() {
        return this.zze == 4 ? (fwe) this.zzf : fwe.o();
    }
}
