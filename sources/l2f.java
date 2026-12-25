// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class l2f extends eae {
    private static volatile ike zzbg;
    private static final l2f zzbir;
    private vbe zzbiq = hle.c;

    static {
        l2f l2fVar = new l2f();
        zzbir = l2fVar;
        eae.c(l2f.class, l2fVar);
    }

    public static l2f f() {
        return zzbir;
    }

    public static l2f g(byte[] bArr) {
        eae eaeVar = (eae) zzbir.a(4);
        try {
            ble bleVar = ble.c;
            bleVar.getClass();
            bleVar.a(eaeVar.getClass()).c(eaeVar, bArr, 0, bArr.length, new d2e());
            bleVar.a(eaeVar.getClass()).b(eaeVar);
            if (eaeVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) eaeVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = bleVar.a(eaeVar.getClass()).g(eaeVar);
                    eaeVar.a(2);
                }
            }
            if (z) {
                return (l2f) eaeVar;
            }
            throw new ece(new qu2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof ece) {
                throw ((ece) e.getCause());
            }
            throw new ece(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw ece.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [ike, java.lang.Object] */
    @Override // eae
    public final Object a(int i) {
        ike ikeVar;
        switch (v2f.a[i - 1]) {
            case 1:
                return new l2f();
            case 2:
                return new i2f(zzbir);
            case 3:
                return new nle(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", k2f.class});
            case 4:
                return zzbir;
            case 5:
                ike ikeVar2 = zzbg;
                if (ikeVar2 != null) {
                    return ikeVar2;
                }
                synchronized (l2f.class) {
                    ike ikeVar3 = zzbg;
                    ikeVar = ikeVar3;
                    if (ikeVar3 == null) {
                        ?? daeVar = new dae();
                        zzbg = daeVar;
                        ikeVar = daeVar;
                    }
                }
                return ikeVar;
            case 6:
                return (byte) 1;
            default:
                pod.b();
            case 7:
                return null;
        }
    }

    public final vbe e() {
        return this.zzbiq;
    }
}
