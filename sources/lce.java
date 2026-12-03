// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lce extends vye {
    private static final lce zzd;
    private static volatile l7f zze;
    private s0f zzc = c8f.d;

    static {
        lce lceVar = new lce();
        zzd = lceVar;
        vye.g(lce.class, lceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new lce();
            case 2:
                return new ice(zzd);
            case 3:
                return new a8f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", dde.class});
            case 4:
                return zzd;
            case 5:
                l7f l7fVar2 = zze;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (lce.class) {
                    l7f l7fVar3 = zze;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zze = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }
}
