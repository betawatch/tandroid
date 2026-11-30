// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cue extends jbe {
    private static final cue zzb;
    private int zzd;
    private int zzf;
    private lse zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private dce zzg = obe.e;
    private hce zzh = vje.e;

    static {
        cue cueVar = new cue();
        zzb = cueVar;
        jbe.k(cue.class, cueVar);
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", e0e.f, "zzg", e0e.e, "zzh", qye.class, "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new cue();
        }
        if (i2 == 4) {
            return new kyd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
