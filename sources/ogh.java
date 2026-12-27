// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ogh extends oqh {
    private static final ogh zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ogh oghVar = new ogh();
        zzb = oghVar;
        oqh.e(ogh.class, oghVar);
    }

    public static mgh l() {
        return (mgh) zzb.j();
    }

    public static /* synthetic */ void m(ogh oghVar, int i) {
        oghVar.zzd |= 2;
        oghVar.zzf = i;
    }

    public static /* synthetic */ void n(ogh oghVar, int i) {
        oghVar.zze = i - 1;
        oghVar.zzd |= 1;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", vqh.y, "zzf"});
        }
        if (i2 == 3) {
            return new ogh();
        }
        if (i2 == 4) {
            return new mgh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
