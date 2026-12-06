// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class ioe extends zvd {
    private static volatile d6e zzbg;
    private static final ioe zzbir;
    private qxd zzbiq = c7e.c;

    static {
        ioe ioeVar = new ioe();
        zzbir = ioeVar;
        zvd.c(ioe.class, ioeVar);
    }

    public static ioe f() {
        return zzbir;
    }

    public static ioe g(byte[] bArr) {
        zvd zvdVar = (zvd) zzbir.a(4);
        try {
            w6e w6eVar = w6e.c;
            w6eVar.getClass();
            w6eVar.a(zvdVar.getClass()).c(zvdVar, bArr, 0, bArr.length, new ynd());
            w6eVar.a(zvdVar.getClass()).b(zvdVar);
            if (zvdVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) zvdVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = w6eVar.a(zvdVar.getClass()).g(zvdVar);
                    zvdVar.a(2);
                }
            }
            if (z) {
                return (ioe) zvdVar;
            }
            throw new zxd(new ur2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof zxd) {
                throw ((zxd) e.getCause());
            }
            throw new zxd(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw zxd.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d6e, java.lang.Object] */
    @Override // zvd
    public final Object a(int i) {
        d6e d6eVar;
        switch (soe.a[i - 1]) {
            case 1:
                return new ioe();
            case 2:
                return new foe(zzbir);
            case 3:
                return new i7e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", hoe.class});
            case 4:
                return zzbir;
            case 5:
                d6e d6eVar2 = zzbg;
                if (d6eVar2 != null) {
                    return d6eVar2;
                }
                synchronized (ioe.class) {
                    d6e d6eVar3 = zzbg;
                    d6eVar = d6eVar3;
                    if (d6eVar3 == null) {
                        ?? yvdVar = new yvd();
                        zzbg = yvdVar;
                        d6eVar = yvdVar;
                    }
                }
                return d6eVar;
            case 6:
                return (byte) 1;
            default:
                i8d.b();
            case 7:
                return null;
        }
    }

    public final qxd e() {
        return this.zzbiq;
    }
}
