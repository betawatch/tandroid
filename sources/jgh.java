// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jgh extends oqh {
    private static final jgh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        jgh jghVar = new jgh();
        zzb = jghVar;
        oqh.e(jgh.class, jghVar);
    }

    public static hgh l() {
        return (hgh) zzb.j();
    }

    public static /* synthetic */ void m(jgh jghVar, int i) {
        jghVar.zzd |= 2;
        jghVar.zzf = i;
    }

    public static /* synthetic */ void n(jgh jghVar, int i) {
        jghVar.zzd |= 4;
        jghVar.zzg = i;
    }

    public static /* synthetic */ void o(jgh jghVar, int i) {
        jghVar.zzd |= 8;
        jghVar.zzh = i;
    }

    public static /* synthetic */ void p(jgh jghVar, int i) {
        jghVar.zze = i - 1;
        jghVar.zzd |= 1;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", yhg.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new jgh();
        }
        if (i2 == 4) {
            return new hgh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
