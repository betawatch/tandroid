// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uvh extends a8h {
    private static final uvh zzb;
    private int zzd;
    private aph zze;
    private long zzf;

    static {
        uvh uvhVar = new uvh();
        zzb = uvhVar;
        a8h.k(uvh.class, uvhVar);
    }

    public static /* synthetic */ void n(uvh uvhVar, aph aphVar) {
        uvhVar.zze = aphVar;
        uvhVar.zzd |= 1;
    }

    public static /* synthetic */ void o(uvh uvhVar, long j) {
        uvhVar.zzd |= 2;
        uvhVar.zzf = j;
    }

    public static jvh p() {
        return (jvh) zzb.f();
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new uvh();
        }
        if (i2 == 4) {
            return new jvh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
