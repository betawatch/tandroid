// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cfh extends oqh {
    private static final cfh zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        cfh cfhVar = new cfh();
        zzb = cfhVar;
        oqh.e(cfh.class, cfhVar);
    }

    public static zeh l() {
        return (zeh) zzb.j();
    }

    public static /* synthetic */ void m(cfh cfhVar, String str) {
        str.getClass();
        cfhVar.zzd |= 1;
        cfhVar.zze = str;
    }

    public static /* synthetic */ void n(cfh cfhVar, String str) {
        str.getClass();
        cfhVar.zzd |= 2;
        cfhVar.zzf = str;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new cfh();
        }
        if (i2 == 4) {
            return new zeh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
