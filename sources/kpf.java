// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kpf extends xxf {
    private static final kpf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        kpf kpfVar = new kpf();
        zzb = kpfVar;
        xxf.e(kpf.class, kpfVar);
    }

    public static ipf l() {
        return (ipf) zzb.j();
    }

    public static /* synthetic */ void m(kpf kpfVar, String str) {
        str.getClass();
        kpfVar.zzd |= 1;
        kpfVar.zze = str;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new kpf();
        }
        if (i2 == 4) {
            return new ipf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
