// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jce extends vye {
    private static final c0f zzd = new kgd((byte) 2);
    private static final jce zze;
    private static volatile l7f zzf;
    private h0f zzc = vye.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [c0f, kgd] */
    static {
        jce jceVar = new jce();
        zze = jceVar;
        vye.g(jce.class, jceVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new jce();
            case 2:
                return new ice(zze);
            case 3:
                return new a8f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", kee.h});
            case 4:
                return zze;
            case 5:
                l7f l7fVar2 = zzf;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (jce.class) {
                    l7f l7fVar3 = zzf;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzf = qyeVar;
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
