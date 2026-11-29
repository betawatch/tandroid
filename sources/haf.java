// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class haf extends umf {
    private static final ymf zzb = new ikd();
    private static final haf zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private xmf zzh = vmf.d;

    static {
        haf hafVar = new haf();
        zzd = hafVar;
        umf.e(haf.class, hafVar);
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", i7f.E});
        }
        if (i2 == 3) {
            return new haf();
        }
        if (i2 == 4) {
            return new vge(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
