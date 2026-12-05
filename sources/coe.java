// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class coe extends uvd {
    private static volatile y5e zzbg;
    private static final coe zzbir;
    private lxd zzbiq = x6e.c;

    static {
        coe coeVar = new coe();
        zzbir = coeVar;
        uvd.c(coe.class, coeVar);
    }

    public static coe f() {
        return zzbir;
    }

    public static coe g(byte[] bArr) {
        uvd uvdVar = (uvd) zzbir.a(4);
        try {
            r6e r6eVar = r6e.c;
            r6eVar.getClass();
            r6eVar.a(uvdVar.getClass()).c(uvdVar, bArr, 0, bArr.length, new tnd());
            r6eVar.a(uvdVar.getClass()).b(uvdVar);
            if (uvdVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) uvdVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = r6eVar.a(uvdVar.getClass()).g(uvdVar);
                    uvdVar.a(2);
                }
            }
            if (z) {
                return (coe) uvdVar;
            }
            throw new uxd(new qr2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof uxd) {
                throw ((uxd) e.getCause());
            }
            throw new uxd(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw uxd.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, y5e] */
    @Override // uvd
    public final Object a(int i) {
        y5e y5eVar;
        switch (moe.a[i - 1]) {
            case 1:
                return new coe();
            case 2:
                return new zne(zzbir);
            case 3:
                return new d7e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", boe.class});
            case 4:
                return zzbir;
            case 5:
                y5e y5eVar2 = zzbg;
                if (y5eVar2 != null) {
                    return y5eVar2;
                }
                synchronized (coe.class) {
                    y5e y5eVar3 = zzbg;
                    y5eVar = y5eVar3;
                    if (y5eVar3 == null) {
                        ?? tvdVar = new tvd();
                        zzbg = tvdVar;
                        y5eVar = tvdVar;
                    }
                }
                return y5eVar;
            case 6:
                return (byte) 1;
            default:
                b8d.b();
            case 7:
                return null;
        }
    }

    public final lxd e() {
        return this.zzbiq;
    }
}
