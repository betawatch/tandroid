// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pif extends buf {
    private static final pif zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        pif pifVar = new pif();
        zzb = pifVar;
        buf.e(pif.class, pifVar);
    }

    public static mif l() {
        return (mif) zzb.j();
    }

    public static /* synthetic */ void m(pif pifVar, String str) {
        str.getClass();
        pifVar.zzd |= 1;
        pifVar.zze = str;
    }

    public static /* synthetic */ void n(pif pifVar, String str) {
        str.getClass();
        pifVar.zzd |= 2;
        pifVar.zzf = str;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new pif();
        }
        if (i2 == 4) {
            return new mif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
