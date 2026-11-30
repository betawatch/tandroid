// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nxe extends p9e {
    private static final nxe zzb;
    private int zzd;
    private tqe zze;
    private long zzf;

    static {
        nxe nxeVar = new nxe();
        zzb = nxeVar;
        p9e.k(nxe.class, nxeVar);
    }

    public static /* synthetic */ void n(nxe nxeVar, tqe tqeVar) {
        nxeVar.zze = tqeVar;
        nxeVar.zzd |= 1;
    }

    public static /* synthetic */ void o(nxe nxeVar, long j) {
        nxeVar.zzd |= 2;
        nxeVar.zzf = j;
    }

    public static cxe p() {
        return (cxe) zzb.f();
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new nxe();
        }
        if (i2 == 4) {
            return new cxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
