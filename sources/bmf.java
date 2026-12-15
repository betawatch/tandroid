// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bmf extends puf {
    private static final bmf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        bmf bmfVar = new bmf();
        zzb = bmfVar;
        puf.e(bmf.class, bmfVar);
    }

    public static zlf l() {
        return (zlf) zzb.j();
    }

    public static /* synthetic */ void m(bmf bmfVar, String str) {
        str.getClass();
        bmfVar.zzd |= 1;
        bmfVar.zze = str;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new bmf();
        }
        if (i2 == 4) {
            return new zlf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
