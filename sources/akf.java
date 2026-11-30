// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class akf extends aof {
    private static final akf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private iof zzg;
    private iof zzh;
    private int zzi;

    static {
        akf akfVar = new akf();
        zzb = akfVar;
        aof.e(akf.class, akfVar);
    }

    public akf() {
        wpf wpfVar = wpf.d;
        this.zzg = wpfVar;
        this.zzh = wpfVar;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", ak2.y, "zzf", sh5.y, "zzg", nff.class, "zzh", nff.class, "zzi", ak2.r});
        }
        if (i2 == 3) {
            return new akf();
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
