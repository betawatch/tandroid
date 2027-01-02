// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class ioh extends dwg {
    private static volatile g6h zzbg;
    private static final ioh zzbir;
    private txg zzbiq = e7h.c;

    static {
        ioh iohVar = new ioh();
        zzbir = iohVar;
        dwg.c(ioh.class, iohVar);
    }

    public static ioh f() {
        return zzbir;
    }

    public static ioh g(byte[] bArr) {
        dwg dwgVar = (dwg) zzbir.a(4);
        try {
            y6h y6hVar = y6h.c;
            y6hVar.getClass();
            y6hVar.a(dwgVar.getClass()).c(dwgVar, bArr, 0, bArr.length, new fog());
            y6hVar.a(dwgVar.getClass()).b(dwgVar);
            if (dwgVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) dwgVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = y6hVar.a(dwgVar.getClass()).g(dwgVar);
                    dwgVar.a(2);
                }
            }
            if (z) {
                return (ioh) dwgVar;
            }
            throw new cyg(new kp2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof cyg) {
                throw ((cyg) e.getCause());
            }
            throw new cyg(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw cyg.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g6h, java.lang.Object] */
    @Override // dwg
    public final Object a(int i) {
        g6h g6hVar;
        switch (soh.a[i - 1]) {
            case 1:
                return new ioh();
            case 2:
                return new foh(zzbir);
            case 3:
                return new k7h(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", hoh.class});
            case 4:
                return zzbir;
            case 5:
                g6h g6hVar2 = zzbg;
                if (g6hVar2 != null) {
                    return g6hVar2;
                }
                synchronized (ioh.class) {
                    g6h g6hVar3 = zzbg;
                    g6hVar = g6hVar3;
                    if (g6hVar3 == null) {
                        ?? cwgVar = new cwg();
                        zzbg = cwgVar;
                        g6hVar = cwgVar;
                    }
                }
                return g6hVar;
            case 6:
                return (byte) 1;
            default:
                tag.b();
            case 7:
                return null;
        }
    }

    public final txg e() {
        return this.zzbiq;
    }
}
