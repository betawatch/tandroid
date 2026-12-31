// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m4i extends ofh {
    private static final m4i zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        m4i m4iVar = new m4i();
        zzb = m4iVar;
        ofh.k(m4i.class, m4iVar);
    }

    public static /* synthetic */ void n(m4i m4iVar, boolean z) {
        m4iVar.zzd |= 8;
        m4iVar.zzh = z;
    }

    public static /* synthetic */ void o(m4i m4iVar) {
        m4iVar.zzd |= 16;
        m4iVar.zzi = 0;
    }

    public static /* synthetic */ void p(m4i m4iVar, long j) {
        m4iVar.zzd |= 4;
        m4iVar.zzg = j;
    }

    public static /* synthetic */ void q(m4i m4iVar) {
        m4iVar.zzd |= 2;
        m4iVar.zzf = true;
    }

    public static e4i r() {
        return (e4i) zzb.f();
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new m4i();
        }
        if (i2 == 4) {
            return new e4i(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
