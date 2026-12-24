// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class iue extends b2e {
    private static volatile dce zzbg;
    private static final iue zzbir;
    private s3e zzbiq = cde.c;

    static {
        iue iueVar = new iue();
        zzbir = iueVar;
        b2e.c(iue.class, iueVar);
    }

    public static iue f() {
        return zzbir;
    }

    public static iue g(byte[] bArr) {
        b2e b2eVar = (b2e) zzbir.a(4);
        try {
            wce wceVar = wce.c;
            wceVar.getClass();
            wceVar.a(b2eVar.getClass()).c(b2eVar, bArr, 0, bArr.length, new ytd());
            wceVar.a(b2eVar.getClass()).b(b2eVar);
            if (b2eVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) b2eVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = wceVar.a(b2eVar.getClass()).g(b2eVar);
                    b2eVar.a(2);
                }
            }
            if (z) {
                return (iue) b2eVar;
            }
            throw new b4e(new is2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof b4e) {
                throw ((b4e) e.getCause());
            }
            throw new b4e(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw b4e.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dce, java.lang.Object] */
    @Override // b2e
    public final Object a(int i) {
        dce dceVar;
        switch (sue.a[i - 1]) {
            case 1:
                return new iue();
            case 2:
                return new fue(zzbir);
            case 3:
                return new ide(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", hue.class});
            case 4:
                return zzbir;
            case 5:
                dce dceVar2 = zzbg;
                if (dceVar2 != null) {
                    return dceVar2;
                }
                synchronized (iue.class) {
                    dce dceVar3 = zzbg;
                    dceVar = dceVar3;
                    if (dceVar3 == null) {
                        ?? a2eVar = new a2e();
                        zzbg = a2eVar;
                        dceVar = a2eVar;
                    }
                }
                return dceVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }

    public final s3e e() {
        return this.zzbiq;
    }
}
