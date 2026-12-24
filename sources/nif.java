// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nif extends sue {
    private static final nif zzb;
    private int zzd;
    private tbf zze;
    private long zzf;

    static {
        nif nifVar = new nif();
        zzb = nifVar;
        sue.k(nif.class, nifVar);
    }

    public static /* synthetic */ void n(nif nifVar, tbf tbfVar) {
        nifVar.zze = tbfVar;
        nifVar.zzd |= 1;
    }

    public static /* synthetic */ void o(nif nifVar, long j) {
        nifVar.zzd |= 2;
        nifVar.zzf = j;
    }

    public static cif p() {
        return (cif) zzb.f();
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new nif();
        }
        if (i2 == 4) {
            return new cif(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
