// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ehf extends dse {
    private static final ehf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ehf ehfVar = new ehf();
        zzb = ehfVar;
        dse.k(ehf.class, ehfVar);
    }

    public static /* synthetic */ void n(ehf ehfVar, boolean z) {
        ehfVar.zzd |= 8;
        ehfVar.zzh = z;
    }

    public static /* synthetic */ void o(ehf ehfVar) {
        ehfVar.zzd |= 16;
        ehfVar.zzi = 0;
    }

    public static /* synthetic */ void p(ehf ehfVar, long j) {
        ehfVar.zzd |= 4;
        ehfVar.zzg = j;
    }

    public static /* synthetic */ void q(ehf ehfVar) {
        ehfVar.zzd |= 2;
        ehfVar.zzf = true;
    }

    public static wgf r() {
        return (wgf) zzb.f();
    }

    @Override // dse
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v0f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ehf();
        }
        if (i2 == 4) {
            return new wgf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
