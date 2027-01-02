// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f4i extends hfh {
    private static final f4i zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        f4i f4iVar = new f4i();
        zzb = f4iVar;
        hfh.k(f4i.class, f4iVar);
    }

    public static /* synthetic */ void n(f4i f4iVar, boolean z) {
        f4iVar.zzd |= 8;
        f4iVar.zzh = z;
    }

    public static /* synthetic */ void o(f4i f4iVar) {
        f4iVar.zzd |= 16;
        f4iVar.zzi = 0;
    }

    public static /* synthetic */ void p(f4i f4iVar, long j) {
        f4iVar.zzd |= 4;
        f4iVar.zzg = j;
    }

    public static /* synthetic */ void q(f4i f4iVar) {
        f4iVar.zzd |= 2;
        f4iVar.zzf = true;
    }

    public static x3i r() {
        return (x3i) zzb.f();
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new f4i();
        }
        if (i2 == 4) {
            return new x3i(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
