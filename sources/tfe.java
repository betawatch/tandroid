// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tfe extends j1f {
    private static final tfe zzi;
    private static volatile z9f zzj;
    private int zzc;
    private afe zzd;
    private ofe zze;
    private kfe zzf;
    private int zzg;
    private boolean zzh;

    static {
        tfe tfeVar = new tfe();
        zzi = tfeVar;
        j1f.g(tfe.class, tfeVar);
    }

    public static sfe k() {
        return (sfe) ((f1f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new tfe();
            case 2:
                return new sfe(zzi);
            case 3:
                return new oaf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                z9f z9fVar2 = zzj;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (tfe.class) {
                    z9f z9fVar3 = zzj;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzj = e1fVar;
                        z9fVar = e1fVar;
                    }
                }
                return z9fVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
            case 7:
                return null;
        }
    }

    public final void j(kfe kfeVar) {
        this.zzf = kfeVar;
        this.zzc |= 4;
    }
}
