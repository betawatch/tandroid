// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ijf extends aof {
    private static final ijf zzb;
    private int zzd;
    private String zze = "";
    private iof zzf;
    private iof zzg;
    private boolean zzh;

    static {
        ijf ijfVar = new ijf();
        zzb = ijfVar;
        aof.e(ijf.class, ijfVar);
    }

    public ijf() {
        wpf wpfVar = wpf.d;
        this.zzf = wpfVar;
        this.zzg = wpfVar;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", kgf.class, "zzg", nff.class, "zzh"});
        }
        if (i2 == 3) {
            return new ijf();
        }
        if (i2 == 4) {
            return new bif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
