// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rjf extends sue {
    private static final rjf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        rjf rjfVar = new rjf();
        zzb = rjfVar;
        sue.k(rjf.class, rjfVar);
    }

    public static /* synthetic */ void n(rjf rjfVar, boolean z) {
        rjfVar.zzd |= 8;
        rjfVar.zzh = z;
    }

    public static /* synthetic */ void o(rjf rjfVar) {
        rjfVar.zzd |= 16;
        rjfVar.zzi = 0;
    }

    public static /* synthetic */ void p(rjf rjfVar, long j) {
        rjfVar.zzd |= 4;
        rjfVar.zzg = j;
    }

    public static /* synthetic */ void q(rjf rjfVar) {
        rjfVar.zzd |= 2;
        rjfVar.zzf = true;
    }

    public static jjf r() {
        return (jjf) zzb.f();
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new rjf();
        }
        if (i2 == 4) {
            return new jjf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
