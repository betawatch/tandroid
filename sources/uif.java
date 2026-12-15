// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uif extends luf {
    private static final uif zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private tuf zzi;
    private tuf zzj;
    private String zzk;

    static {
        uif uifVar = new uif();
        zzb = uifVar;
        luf.e(uif.class, uifVar);
    }

    public uif() {
        hwf hwfVar = hwf.d;
        this.zzi = hwfVar;
        this.zzj = hwfVar;
        this.zzk = "";
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", hn7.h, "zzf", "zzg", bm2.r, "zzh", "zzi", nof.class, "zzj", nof.class, "zzk"});
        }
        if (i2 == 3) {
            return new uif();
        }
        if (i2 == 4) {
            return new loe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
