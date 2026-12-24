// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tgf extends sue {
    private static final tgf zzb;
    private int zzd;
    private qve zze = d3f.e;
    private String zzf = "";
    private boolean zzg;

    static {
        tgf tgfVar = new tgf();
        zzb = tgfVar;
        sue.k(tgf.class, tgfVar);
    }

    public static /* synthetic */ void n(tgf tgfVar, boolean z) {
        tgfVar.zzd |= 2;
        tgfVar.zzg = z;
    }

    public static tgf o() {
        return zzb;
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", jgf.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new tgf();
        }
        if (i2 == 4) {
            return new tff(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
