// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jbf extends umf {
    private static final jbf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        jbf jbfVar = new jbf();
        zzb = jbfVar;
        umf.e(jbf.class, jbfVar);
    }

    public static gbf l() {
        return (gbf) zzb.j();
    }

    public static /* synthetic */ void m(jbf jbfVar, String str) {
        str.getClass();
        jbfVar.zzd |= 1;
        jbfVar.zze = str;
    }

    public static /* synthetic */ void n(jbf jbfVar, String str) {
        str.getClass();
        jbfVar.zzd |= 2;
        jbfVar.zzf = str;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new jbf();
        }
        if (i2 == 4) {
            return new gbf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
