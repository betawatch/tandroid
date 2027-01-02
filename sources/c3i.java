// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c3i extends hfh {
    private static final c3i zzb;
    private int zzd;
    private hwh zze;
    private long zzf;

    static {
        c3i c3iVar = new c3i();
        zzb = c3iVar;
        hfh.k(c3i.class, c3iVar);
    }

    public static /* synthetic */ void n(c3i c3iVar, hwh hwhVar) {
        c3iVar.zze = hwhVar;
        c3iVar.zzd |= 1;
    }

    public static /* synthetic */ void o(c3i c3iVar, long j) {
        c3iVar.zzd |= 2;
        c3iVar.zzf = j;
    }

    public static r2i p() {
        return (r2i) zzb.f();
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new c3i();
        }
        if (i2 == 4) {
            return new r2i(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
