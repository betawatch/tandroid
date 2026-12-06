// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fee extends p0f {
    private static final fee zzd;
    private static volatile f9f zze;
    private m2f zzc = w9f.d;

    static {
        fee feeVar = new fee();
        zzd = feeVar;
        p0f.g(fee.class, feeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new fee();
            case 2:
                return new cee(zzd);
            case 3:
                return new u9f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", xee.class});
            case 4:
                return zzd;
            case 5:
                f9f f9fVar2 = zze;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (fee.class) {
                    f9f f9fVar3 = zze;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zze = k0fVar;
                        f9fVar = k0fVar;
                    }
                }
                return f9fVar;
            case 6:
                return (byte) 1;
            default:
                i8d.b();
            case 7:
                return null;
        }
    }
}
