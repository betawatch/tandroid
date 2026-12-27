// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class beh extends oqh {
    private static final sqh zzb = new jff();
    private static final beh zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private rqh zzh = pqh.d;

    static {
        beh behVar = new beh();
        zzd = behVar;
        oqh.e(beh.class, behVar);
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", ihh.H});
        }
        if (i2 == 3) {
            return new beh();
        }
        if (i2 == 4) {
            return new pkg(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
