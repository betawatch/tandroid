// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class aef extends aof {
    private static final aef zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        aef aefVar = new aef();
        zzb = aefVar;
        aof.e(aef.class, aefVar);
    }

    public static ydf l() {
        return (ydf) zzb.j();
    }

    public static /* synthetic */ void m(aef aefVar, int i) {
        aefVar.zzd |= 2;
        aefVar.zzf = i;
    }

    public static /* synthetic */ void n(aef aefVar, int i) {
        aefVar.zze = i - 1;
        aefVar.zzd |= 1;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", uef.y, "zzf"});
        }
        if (i2 == 3) {
            return new aef();
        }
        if (i2 == 4) {
            return new ydf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
